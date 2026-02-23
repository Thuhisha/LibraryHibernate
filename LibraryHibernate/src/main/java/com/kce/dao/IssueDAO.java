package com.kce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.kce.bean.Issue;
import com.kce.util.HibernateUtil;
import java.util.Date;

public class IssueDAO {

    public boolean recordIssue(Issue issue) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(issue);

        tx.commit();
        session.close();
        return true;
    }

    public boolean closeIssue(int issueID) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Issue issue = session.get(Issue.class, issueID);

        if (issue == null) {
            session.close();
            return false;
        }

        issue.setReturnDate(new Date());
        session.update(issue);

        tx.commit();
        session.close();
        return true;
    }
}