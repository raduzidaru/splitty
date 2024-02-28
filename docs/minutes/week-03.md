# The Minutes :)
## TA
- Make sure you commit/merge/approve/comment enough every week :)
- Go to the lectures
- Check Gitlab for feedback on meetings
- Git assignment is now graded on brightspace

## Main agenda points
- Improvements: 
  - Partial Personal deadlines to smoothen up things 
  - Create smaller tasks because for week 2, they were unclear/too broad 

- Start tracking time spent on tasks through gitlab (part of mandatory assignment!) 
  - Check time spent on tasks to find average, so we can figure out whether we are spending too little/too much time on OOPP 

- For Sunday meetings: Chair presents problems and the rest finds solutions for these. 

- Pelle: do a final review for CoC and send it in for final review for others to check.  

- Class structure: 
  - User linked with Event and User linked with Expense 
  - Between user and event a Participant table as a linking table 
  - Change Linking between User to Expense and instead link Expense and Participant because issues like user could technically have a expense but user is not part of event. 
  - User: language and name (and later on possibly an email address if we add the email notification extension) 
  - Temporary final class structure: 
    User (user, id)  
    Participates (username, email, user_id)  
    
    User one to many with Participates, Participates one-to-many with Expense, Participates many-to-one with Event, Event one-to-many with Expense 
 
- Due to some disagreements and a time shortage, another small meeting will be held on Wednesday (during IDM lab) to discuss mainly the class structure

- Task list for this week will be created at the latest on wednesday. 
  - Everyone can afterwards pick up a few tasks for this week through the gitlab issue boards


- Feedback:  
  - Improve time management: spent too much time on class structure topic, so we had to rush in the end. 