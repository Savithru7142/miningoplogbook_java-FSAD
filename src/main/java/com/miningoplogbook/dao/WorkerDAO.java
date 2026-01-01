package com.miningoplogbook.dao;

import com.miningoplogbook.entity.Worker;
import com.miningoplogbook.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class WorkerDAO {
    public void save(Worker w){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.persist(w); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void update(Worker w){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); s.merge(w); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public void delete(int id){ Transaction tx=null;
        try(Session s=HibernateUtil.getSession()){ tx=s.beginTransaction(); Worker x=s.get(Worker.class,id);
            if(x!=null)s.remove(x); else System.out.println("Worker not found"); tx.commit();}
        catch(Exception e){ if(tx!=null)tx.rollback(); e.printStackTrace();}
    }
    public Worker findById(int id){ try(Session s=HibernateUtil.getSession()){ return s.get(Worker.class,id);} }
    public List<Worker> listAll(){ try(Session s=HibernateUtil.getSession()){ return s.createQuery("from Worker",Worker.class).list();} }
}
