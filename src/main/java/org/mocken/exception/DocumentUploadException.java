package org.mocken.exception;

public class DocumentUploadException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public DocumentUploadException() {
		super();
	}
	
	public DocumentUploadException(String info) {
		super(info);
	}
	
	public DocumentUploadException (String info, Throwable t) {
		super(info,t);
	}

}
