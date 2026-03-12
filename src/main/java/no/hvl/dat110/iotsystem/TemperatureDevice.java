package no.hvl.dat110.iotsystem;

import no.hvl.dat110.broker.BrokerServer;
import no.hvl.dat110.client.Client;
import no.hvl.dat110.common.TODO;

public class TemperatureDevice {

	private static final int COUNT = 10;

	public static void main(String[] args) {

		// simulated / virtual temperature sensor
		TemperatureSensor sn = new TemperatureSensor();
		Client sensor = new Client("sensor", Common.BROKERHOST, Common.BROKERPORT);
			sensor.connect();

			for(int i =1;i<=COUNT;i++){
				int temp = sn.read();
				sensor.publish(Common.TEMPTOPIC,String.valueOf(temp));
			}

			sensor.disconnect();

		System.out.println("Temperature device stopping ... ");


	}
}
