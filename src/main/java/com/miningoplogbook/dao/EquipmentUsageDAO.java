package com.miningoplogbook.dao;

import com.miningoplogbook.entity.EquipmentUsage;
import com.miningoplogbook.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class EquipmentUsageDAO {
    public void save(EquipmentUsage u){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.persist(u); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void update(EquipmentUsage u){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.merge(u); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void delete(int id){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); EquipmentUsage x=s.get(EquipmentUsage.class,id);
            if(x!=null)s.remove(x); else System.out.println("Usage not found"); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public EquipmentUsage findById(int id){ try(Session s=HibernateUtil.getSession()){ return s.get(EquipmentUsage.class,id);} }
    public List<EquipmentUsage> listAll(){ try(Session s=HibernateUtil.getSession()){ return s.createQuery("from EquipmentUsage",EquipmentUsage.class).list();} }
}
