package com.hexaware.day17.bank;
public class BusinessTransferException extends RuntimeException {
 public BusinessTransferException(String m){super(m);} public BusinessTransferException(String m,Throwable t){super(m,t);}
}
