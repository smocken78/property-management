package org.mocken.exception;

public class ApplicationException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ApplicationException() {
		super();
	}
	
	public ApplicationException(String info) {
		super(info);
	}
	
	public ApplicationException (String info, Throwable t) {
		super(info,t);
	}

}
