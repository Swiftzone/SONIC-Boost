package com.tl.sonicboost;
import io.github.muntashirakon.adb.AbsAdbConnectionManager;
import java.security.*;import java.security.cert.Certificate;import java.math.BigInteger;import java.util.Date;import java.io.*;
import org.bouncycastle.asn1.x500.X500Name;import org.bouncycastle.cert.jcajce.*;import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
public class LocalAdb extends AbsAdbConnectionManager {
 private final KeyPair keys;private final Certificate cert;
 LocalAdb() throws Exception {setApi(android.os.Build.VERSION.SDK_INT);KeyPairGenerator gen=KeyPairGenerator.getInstance("RSA");gen.initialize(2048);keys=gen.generateKeyPair();X500Name name=new X500Name("CN=Sonic Boost");long now=System.currentTimeMillis();cert=new JcaX509CertificateConverter().getCertificate(new JcaX509v3CertificateBuilder(name,new BigInteger(80,new SecureRandom()).abs(),new Date(now-86400000L),new Date(now+31536000000L),name,keys.getPublic()).build(new JcaContentSignerBuilder("SHA256withRSA").build(keys.getPrivate())));}
 @Override protected PrivateKey getPrivateKey(){return keys.getPrivate();}
 @Override protected Certificate getCertificate(){return cert;}
 @Override protected String getDeviceName(){return "Sonic Boost";}
 void grant(int pairPort,String code,int connectPort) throws Exception {try{pair("127.0.0.1",pairPort,code);connect("127.0.0.1",connectPort);try(InputStream in=openStream("shell:pm grant com.tl.sonicboost android.permission.DUMP").openInputStream()){byte[] buf=new byte[1024];while(in.read(buf)!=-1){}}}finally{close();}}
}