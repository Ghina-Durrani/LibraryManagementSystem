package Model;
import Enum.RequestStatus;

import java.io.Serializable;
import java.time.LocalDate;

public class IssueRequest implements Serializable {

    private int requestId;
    private Student  student;
    private Book book;
    private LocalDate requestDate;
    private RequestStatus status;

    public IssueRequest(int requestId, Student student, Book book) {
        this.requestId   = requestId;
        this.student     = student;
        this.book        = book;
        this.requestDate = LocalDate.now();
        this.status      = RequestStatus.PENDING;
    }

    public int getRequestId(){ return requestId; }
    public Student getStudent() { return student; }
    public Book getBook(){ return book; }
    public LocalDate getRequestDate() { return requestDate; }
    public RequestStatus getStatus() { return status; }

    public void setStatus(RequestStatus status)      { this.status = status; }

    @Override
    public String toString() {
        return "IssueRequest{requestId='" + requestId +
                "', student='" + student.getName() +
                "', book='" + book.getTitle() +
                "', date=" + requestDate +
                ", status=" + status + "}";
    }
}