package com.miningoplogbook.dao;

import com.miningoplogbook.entity.ProductionLog;
import com.miningoplogbook.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class ProductionLogDAO {
    public void save(ProductionLog p){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.persist(p); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void update(ProductionLog p){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.merge(p); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void delete(int id){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); ProductionLog x=s.get(ProductionLog.class,id);
            if(x!=null)s.remove(x); else System.out.println("Production log not found"); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public ProductionLog findById(int id){ try(Session s=HibernateUtil.getSession()){ return s.get(ProductionLog.class,id);} }
    public List<ProductionLog> listAll(){ try(Session s=HibernateUtil.getSession()){ return s.createQuery("from ProductionLog",ProductionLog.class).list();} }
}
