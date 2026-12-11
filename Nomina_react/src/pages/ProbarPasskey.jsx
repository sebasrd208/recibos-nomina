import { crearCredencialPasskey, registrarCredencialPasskey } from '../api/passkeyService';

function ProbarPasskey() {

    const probarRegistro = async () => {
        try {
            // 1. Crear la credencial mediante Windows Hello
            const credencial = await crearCredencialPasskey();

            console.log('Credencial creada:', credencial);

            // 2. Convertir la credencial a JSON
            const credencialJSON = JSON.parse(
                JSON.stringify(credencial)
            );

            console.log('Credencial preparada para enviar:', credencialJSON);

            // 3. Enviar la credencial a Spring Security
            const resultado = await registrarCredencialPasskey(credencialJSON);

            console.log('Resultado del registro:', resultado);

        } catch (error) {
            console.error(
                'Error durante el registro:',
                error.response?.data || error.message || error
            );
        }
    };


    return (
        <div>
            <h2>Prueba de Passkeys</h2>

            <button onClick={probarRegistro} type="submit">
                Obtener opciones de registro
            </button>
        </div>
    );
}

export default ProbarPasskey;
