import { crearAxios } from './axiosConfig';

const api = crearAxios('https://192.168.1.72.nip.io:8090');

const base64UrlABytes = (valor) => {
    const base64 = valor
        .replace(/-/g, '+')
        .replace(/_/g, '/');

    const padding = '='.repeat((4 - base64.length % 4) % 4);

    const binario = atob(base64 + padding);

    return Uint8Array.from(
        binario,
        caracter => caracter.charCodeAt(0)
    );
};

export const obtenerOpcionesRegistro = async () => {
    const respuesta = await api.post('/webauthn/register/options');
    return respuesta.data;
};

export const crearCredencialPasskey = async () => {

    const opciones = await obtenerOpcionesRegistro();
    opciones.challenge = base64UrlABytes(opciones.challenge);

    opciones.user.id = base64UrlABytes(opciones.user.id);

    opciones.excludeCredentials = opciones.excludeCredentials.map(
        credencial => ({
            ...credencial,
            id: base64UrlABytes(credencial.id)
        })
    );

    const credencial = await navigator.credentials.create({
        publicKey: opciones
    });

    const transports = credencial.response.getTransports?.() || [];

    console.log("Transportes de la credencial:", transports);

    console.log("Credencial creada: " + JSON.stringify(credencial));
    console.log("Authenticator attachment:", credencial?.authenticatorAttachment);
    console.log(
        "Client Extension Results:" +
        JSON.stringify(credencial?.getClientExtensionResults())
    );

    console.log("Transportes de la credencial:" + JSON.stringify(credencial.response.getTransports()));

    //return credencial;
    return {
        credential: credencial,
        transports,
        clientExtensionResults: credencial.getClientExtensionResults()
    };
};

export const registrarCredencialPasskey = async (datosCredencial) => {
    const credencial = datosCredencial.credential;

    const datos = {
        publicKey: {
            credential: {
                id: credencial.id,
                rawId: credencial.rawId,
                response: {
                    attestationObject: credencial.response.attestationObject,
                    clientDataJSON: credencial.response.clientDataJSON,
                    transports: datosCredencial.transports
                },
                type: credencial.type,
                clientExtensionResults: datosCredencial.clientExtensionResults,
                authenticatorAttachment: credencial.authenticatorAttachment
            },
            label: 'Google Password Manager'
        }
    };

    const respuesta = await api.post('/webauthn/register', datos);
    return respuesta.data;
};

//transports: credencial.response.transports
export const consultarPasskeyDisponible = async (usuario) => {
    const respuesta = await api.get('/usuarios/passkey/disponible', {
        params: { usuario }
    });

    return respuesta.data.tienePasskey;
};

export const obtenerEstadoPasskey = async (username) => {
    const respuesta = await api.get('/usuarios/passkey/estado', {
        params: { username }
    });

    return respuesta.data;
};

export const actualizarEstadoPasskey = async (datos) => {
    const respuesta = await api.put('/usuarios/passkey/estado', datos);

    return respuesta.data;
};

const bytesABase64Url = (valor) => {
    const bytes = new Uint8Array(valor);
    let binario = '';

    bytes.forEach(byte => {
        binario += String.fromCharCode(byte);
    });

    return btoa(binario)
        .replace(/\+/g, '-')
        .replace(/\//g, '_')
        .replace(/=+$/g, '');
};

export const obtenerOpcionesAutenticacion = async (username) => {
    const respuesta = await api.post(
        '/webauthn/authenticate/options-user',
        { username }
    );

    const opciones = respuesta.data;
    opciones.userVerification = opciones.userVerification.value;

    opciones.challenge = base64UrlABytes(
        opciones.challenge.bytes
    );

    opciones.allowCredentials = (opciones.allowCredentials || []).map(
        credencial => ({
            ...credencial,
            id: base64UrlABytes(credencial.id.bytes),
            type: credencial.type.value,
            transports: credencial.transports?.map(t => t.value) || []
        })
    );

    return opciones;
};

export const autenticarConPasskey = async (username) => {
    localStorage.removeItem('username');
    localStorage.removeItem('password');
    const opciones = await obtenerOpcionesAutenticacion(username);

    const credencial = await navigator.credentials.get({
        publicKey: opciones
    });

    if (!credencial) {
        throw new Error('No se obtuvo ninguna credencial Passkey');
    }

    const datos = {
        id: credencial.id,
        rawId: bytesABase64Url(credencial.rawId),
        response: {
            authenticatorData: bytesABase64Url(
                credencial.response.authenticatorData
            ),
            clientDataJSON: bytesABase64Url(
                credencial.response.clientDataJSON
            ),
            signature: bytesABase64Url(
                credencial.response.signature
            ),
            userHandle: credencial.response.userHandle
                ? bytesABase64Url(credencial.response.userHandle)
                : null
        },
        type: credencial.type,
        clientExtensionResults: credencial.getClientExtensionResults(),
        authenticatorAttachment: credencial.authenticatorAttachment
    };

    const respuesta = await api.post('/login/webauthn', datos);

    return respuesta.data;
};
