package com.miningoplogbook.dao;

import com.miningoplogbook.entity.Minesite;
import com.miningoplogbook.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class MineSiteDAO {
    public void save(Minesite m){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.persist(m); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void update(Minesite m){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.merge(m); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void delete(int id){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); Minesite x=s.get(Minesite.class,id);
            if(x!=null)s.remove(x); else System.out.println("Mine not found"); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public Minesite findById(int id){ try(Session s=HibernateUtil.getSession()){ return s.get(Minesite.class,id);} }
    public List<Minesite> listAll(){ try(Session s=HibernateUtil.getSession()){ return s.createQuery("from MineSite",Minesite.class).list();} }
}
