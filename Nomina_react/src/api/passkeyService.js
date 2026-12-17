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
    console.log('Credenciales excluidas: '+JSON.stringify(opciones.excludeCredentials, null, 4));

    const credencial = await navigator.credentials.create({
        publicKey: opciones
    });

    return credencial;
};

export const registrarCredencialPasskey = async (credencial) => {
    const datos = {
        publicKey: {
            credential: {
                id: credencial.id,
                rawId: credencial.rawId,
                response: {
                    attestationObject: credencial.response.attestationObject,
                    clientDataJSON: credencial.response.clientDataJSON,
                    transports: credencial.response.transports
                },
                type: credencial.type,
                clientExtensionResults: credencial.clientExtensionResults,
                authenticatorAttachment: credencial.authenticatorAttachment
            },
            label: 'Google Password Manager'
        }
    };

    const respuesta = await api.post('/webauthn/register', datos);

    return respuesta.data;
};
