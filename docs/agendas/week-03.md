## Agenda Week 3

This is the week 3 agenda for group 3.

---

Date:           27-02-2024
Time:           15:45
Location:       DW PC1 Cubicle 1
Main focus:     Reviewing and refining collaborative processes
Chair:          Tim Raaymakers
Minute Man:     Aryan Akbari Chianeh
Attendees:      6


# Opening
- Check that everyone is present. How is everyone doing? (1 min)
- Any important announcements or questions from anyone before we begin. (1 min)
- Quick recap of how everyone experienced last week. Feedback later. (5 min)

# Approval of the agenda
- Make sure everyone agrees on the agenda points needed to be discussed. (0-1 min)
- If anyone wants to discuss anything extra, such as feedback for last week, it can be added now. (3 min)

# Announcements from/Questions for the TA
- If the TA has any announcements or new information about the project. (0-2 min)
- If anyone has any questions for the TA, they can be asked now. (0-2 min)
  - Q: Do we have permissions to make MR Approvals required? (1 min)
  - Q: Is our invite code generation good enough? (2 min)

# Main Agenda Points
- Have deadlines for individual tasks? (5 min)
- How many hours do we want to commit weekly? (5 min)
- Who should lead Sunday meetings? (3 min)
- Pelle: Questions after having read the CoC draft? (5-10 min)
- Review database schema:
  - Do we keep the User class? (5 min)
  - How do we store who is owner and admin of an event? (5 min)
- Assign tasks for next week (5-10 min)

# Feedback and Question round
- What went well and/or wrong this meeting and how could we improve the next one? (2 min)
- If anyone has any important questions for other team members, they can be asked now. (0-2 min)

# Closing
- Thank everyone for being here and providing input. The meeting is now over. (1 min)

---

# Required preparations
- Finish all remaining CoC sections **by monday**!
- Pelle: Review CoC draft
- Tim: Prepare database ERD
- ???: Create subtasks for coming week

---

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