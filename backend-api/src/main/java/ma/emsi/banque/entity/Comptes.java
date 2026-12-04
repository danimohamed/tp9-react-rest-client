package ma.emsi.banque.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Wrapper used to marshal a java.util.List&lt;Compte&gt; to XML
 * (JAXB cannot marshal a raw list as a document root).
 */
@XmlRootElement(name = "comptes")
@XmlAccessorType(XmlAccessType.FIELD)
public class Comptes {

    @XmlElement(name = "compte")
    private List<Compte> comptes = new ArrayList<>();

    public Comptes() {
    }

    public Comptes(List<Compte> comptes) {
        this.comptes = comptes;
    }

    public List<Compte> getComptes() {
        return comptes;
    }
}
