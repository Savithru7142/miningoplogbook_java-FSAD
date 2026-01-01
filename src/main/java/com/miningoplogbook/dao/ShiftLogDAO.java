package com.miningoplogbook.dao;

import com.miningoplogbook.entity.ShiftLog;
import com.miningoplogbook.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class ShiftLogDAO {
    public void save(ShiftLog sh){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.persist(sh); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void update(ShiftLog sh){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.merge(sh); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void delete(int id){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); ShiftLog x=s.get(ShiftLog.class,id);
            if(x!=null)s.remove(x); else System.out.println("Shift not found"); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public ShiftLog findById(int id){ try(Session s=HibernateUtil.getSession()){ return s.get(ShiftLog.class,id);} }
    public List<ShiftLog> listAll(){ try(Session s=HibernateUtil.getSession()){ return s.createQuery("from ShiftLog",ShiftLog.class).list();} }
}
