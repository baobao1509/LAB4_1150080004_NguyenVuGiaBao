package week_04;
import java.security.*;import javax.swing.*;
class DhForm extends LabForm {
 KeyPair pair; PublicKey peer; byte[] secret;
 DhForm(boolean alice){super((alice?"Alice":"Bob")+" - Diffie-Hellman");String me=alice?"Alice":"Bob",other=alice?"Bob":"Alice",a=alice?"A":"B",b=alice?"B":"A";
 JTextArea pub=area("Public key",2,false);button(me+"'s Key Generate",()->{pair=alice?CryptoUtil.generateDhKeyPair():CryptoUtil.generateDhKeyPair(LocalExchange.loadPublicKey("A.pub"));peer=null;secret=null;LocalExchange.savePublicKey(a+".pub",pair.getPublic());pub.setText(CryptoUtil.toBase64(pair.getPublic().getEncoded()));event(me,"GENERATE");});
 JTextArea p=area(other+" public key",2,false);button(other+"'s Key Display",()->{peer=LocalExchange.loadPublicKey(b+".pub");secret=null;p.setText(CryptoUtil.toBase64(peer.getEncoded()));});
 JTextArea shared=area("Shared secret",2,false);JTextField fp=field("Vân tay SHA-256", "");fp.setEditable(false);JTextField key=field("Khóa DES (HEX)","");key.setEditable(false);
 button("Make Secret Key",()->{if(pair==null||peer==null)throw new IllegalStateException("Generate và Display trước");secret=CryptoUtil.sharedSecret(pair.getPrivate(),peer);shared.setText(CryptoUtil.toBase64(secret));fp.setText(CryptoUtil.fingerprint(secret));event(me,"MAKE_SECRET");});
 button("Encrypt Secret Key",()->{if(secret==null)throw new IllegalStateException("Make Secret Key trước");key.setText(CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret)));LocalExchange.saveText(a+".txt",key.getText());event(me,"SAVE "+a+".TXT");});finish();}
}
