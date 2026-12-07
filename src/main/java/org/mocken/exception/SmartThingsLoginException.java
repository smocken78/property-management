package org.mocken.exception;

public class SmartThingsLoginException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public SmartThingsLoginException() {
		super();
	}
	
	public SmartThingsLoginException(String info) {
		super(info);
	}
	
	public SmartThingsLoginException (String info, Throwable t) {
		super(info,t);
	}

}
