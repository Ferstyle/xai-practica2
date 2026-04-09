/*

* Copyright (c) Joan-Manuel Marques 2013. All rights reserved.
* DO NOT ALTER OR REMOVE COPYRIGHT NOTICES OR THIS FILE HEADER.
*
* This file is part of the practical assignment of Distributed Systems course.
*
* This code is free software: you can redistribute it and/or modify
* it under the terms of the GNU General Public License as published by
* the Free Software Foundation, either version 3 of the License, or
* (at your option) any later version.
*
* This code is distributed in the hope that it will be useful,
* but WITHOUT ANY WARRANTY; without even the implied warranty of
* MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
* GNU General Public License for more details.
*
* You should have received a copy of the GNU General Public License
* along with this code.  If not, see <http://www.gnu.org/licenses/>.
*/

package udp.client;


import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.uoc.dpcs.lsim.logger.LoggerManager.Level;
import lsim.library.api.LSimLogger;


/**
 * @author Joan-Manuel Marques
 *
 */

public class RemoteMapUDPclient {

	public RemoteMapUDPclient() {
	}
	
	public Map<String, String> getMap (List<Key> keys) {
		Map<String, String> map = new HashMap<String, String>();
		int i = 1;
		for (Key key : keys) {
			LSimLogger.log(
					Level.TRACE,
					"["+i+"] Query for key "+key.getKey()+" at "+ key.getServerAddress() +":"+key.getServerPort()
					);

			String value = get(key.getKey(), key.getServerAddress(), key.getServerPort());

			LSimLogger.log(Level.TRACE, "["+i+"] RemoteMap("+key.getKey()+"): "+ value);
			i++;
			map.put(key.getKey(), value);
		}

		return map;
	}
	
	private String get(String key, String server_address, int server_port){
		LSimLogger.log(Level.INFO, "inici RemoteMapUDPclient.get ");
		LSimLogger.log(Level.TRACE, "key: " + key);
		LSimLogger.log(Level.TRACE, "server_address: " + server_address);
		LSimLogger.log(Level.TRACE, "server_port: " + server_port);

		DatagramSocket socket = null;
		String resposta = null;

		/* Implementa la part client UDP / Implement UDP client's side / Implementa la parte cliente UDP */
		
		try {
		    // 1. Crear socket
		    socket = new DatagramSocket();

		    // 2. Preparar dirección del servidor
		    InetAddress address = InetAddress.getByName(server_address);

		    // 3. Preparar mensaje (clave)
		    byte[] sendData = key.getBytes();

		    DatagramPacket sendPacket = new DatagramPacket(
		            sendData, sendData.length, address, server_port);

		    // 4. Enviar paquete
		    socket.send(sendPacket);

		    // 5. Preparar buffer para recibir respuesta
		    byte[] receiveData = new byte[1024];
		    DatagramPacket receivePacket = new DatagramPacket(
		            receiveData, receiveData.length);

		    // 6. Recibir respuesta
		    socket.receive(receivePacket);

		    // 7. Convertir respuesta a String
		    resposta = new String(
		            receivePacket.getData(),
		            0,
		            receivePacket.getLength()
		    );

		    // 8. Cerrar socket
		    socket.close();

		} catch (Exception e) {
		    e.printStackTrace();
		}
		
		return resposta;
	}
}