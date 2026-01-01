package com.miningoplogbook.dao;

import com.miningoplogbook.entity.Equipment;
import com.miningoplogbook.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class EquipmentDAO {
    public void save(Equipment e){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.persist(e); tx.commit();}
        catch(Exception ex){ if(tx!=null)tx.rollback(); ex.printStackTrace();}
    }
    public void update(Equipment e){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.merge(e); tx.commit();}
        catch(Exception ex){ if(tx!=null)tx.rollback(); ex.printStackTrace();}
    }
    public void delete(int id){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); Equipment x=s.get(Equipment.class,id);
            if(x!=null)s.remove(x); else System.out.println("Equipment not found"); tx.commit();}
        catch(Exception ex){ if(tx!=null)tx.rollback(); ex.printStackTrace();}
    }
    public Equipment findById(int id){ try(Session s=HibernateUtil.getSession()){ return s.get(Equipment.class,id);} }
    public List<Equipment> listAll(){ try(Session s=HibernateUtil.getSession()){ return s.createQuery("from Equipment",Equipment.class).list();} }
}
