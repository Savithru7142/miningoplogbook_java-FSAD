package com.miningoplogbook.dao;

import com.miningoplogbook.entity.SafetyIncident;
import com.miningoplogbook.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class SafetyIncidentDAO {
    public void save(SafetyIncident si){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.persist(si); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void update(SafetyIncident si){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.merge(si); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void delete(int id){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); SafetyIncident x=s.get(SafetyIncident.class,id);
            if(x!=null)s.remove(x); else System.out.println("Incident not found"); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public SafetyIncident findById(int id){ try(Session s=HibernateUtil.getSession()){ return s.get(SafetyIncident.class,id);} }
    public List<SafetyIncident> listAll(){ try(Session s=HibernateUtil.getSession()){ return s.createQuery("from SafetyIncident",SafetyIncident.class).list();} }
}
