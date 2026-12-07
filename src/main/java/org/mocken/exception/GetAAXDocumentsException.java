package org.mocken.exception;

public class GetAAXDocumentsException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public GetAAXDocumentsException() {
		super();
	}
	
	public GetAAXDocumentsException(String info) {
		super(info);
	}
	
	public GetAAXDocumentsException (String info, Throwable t) {
		super(info,t);
	}

}
