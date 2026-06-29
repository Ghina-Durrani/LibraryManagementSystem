package Service;

import Enum.RequestStatus;
import Enum.Status;
import Model.Book;
import Model.IssueRequest;
import Model.Student;
import Model.User;
import Enum.Role;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class IssueRequestService {
    private static int count=1;
    private List<IssueRequest> requests;
    private UserService userService;
    private BookService bookService;
    private TransactionService transactionService;

    public IssueRequestService(UserService userService, BookService bookService,
                               TransactionService transactionService) {
        this.requests           = new ArrayList<>();
        this.userService        = userService;
        this.bookService        = bookService;
        this.transactionService = transactionService;
    }

    //Student request

    public void requestBook(int studentId, int bookId) {

        User user = userService.searchById(studentId);
        if (user == null) return;
        Student student = (Student) user;

        Book book = bookService.getBook(bookId);
        if (book == null) {
            System.out.println("Request failed: Book ID " + bookId + " not found.");
            return;
        }

        if (!student.canBorrow()) {
            System.out.println("Request failed: " + student.getName() +
                    " has reached the borrow limit of " + student.getMaxBook() + " books.");
            return;
        }

        if (!book.isAvailableCopies()) {
            System.out.println("Request failed: No available copies of '" + book.getTitle() + "'.");
            return;
        }

        for (IssueRequest r : requests) {
            if (r.getStudent().getUserId() == studentId
                    && r.getBook().getBookId() == bookId
                    && r.getStatus() == RequestStatus.PENDING) {
                System.out.println("Request failed: A pending request for '" +
                        book.getTitle() + "' already exists.");
                return;
            }
        }

        int requestId = count++;
        IssueRequest request = new IssueRequest(requestId, student, book);
        requests.add(request);

        System.out.println("Book request raised successfully.");
        System.out.println("  Request ID : " + requestId);
        System.out.println("  Student    : " + student.getName());
        System.out.println("  Book       : " + book.getTitle());
    }

    // Admin approve a request

    public void approveRequest(int requestId) {
        IssueRequest request = findById(requestId);
        if (request == null) return;

        if (request.getStatus() != RequestStatus.PENDING) {
            System.out.println("Approve failed: Request " + requestId +
                    " is already " + request.getStatus() + ".");
            return;
        }

        request.setStatus(RequestStatus.APPROVED);
        transactionService.issueBook(request.getStudent().getUserId(),
                request.getBook().getBookId());

        System.out.println("Request " + requestId + " approved.");
    }

    //Admin reject a request

    public void rejectRequest(int requestId) {
        IssueRequest request = findById(requestId);
        if (request == null) return;

        if (request.getStatus() != RequestStatus.PENDING) {
            System.out.println("Reject failed: Request " + requestId +
                    " is already " + request.getStatus() + ".");
            return;
        }

        request.setStatus(RequestStatus.REJECTED);
        System.out.println("Request " + requestId + " rejected.");
    }

    //View

    public void viewAllRequests() {
        if (requests.isEmpty()) {
            System.out.println("No requests found.");
            return;
        }
        System.out.println("========== ALL REQUESTS ==========");
        for (IssueRequest r : requests) {
            System.out.println(r);
        }
    }

    public void viewPendingRequests() {
        boolean found = false;
        System.out.println("========== PENDING REQUESTS ==========");
        for (IssueRequest r : requests) {
            if (r.getStatus() == RequestStatus.PENDING) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) System.out.println("No pending requests.");
    }

    public void viewRequestsByStudent(int studentId) {
        boolean found = false;
        System.out.println("===== REQUESTS FOR STUDENT ID: " + studentId + " =====");
        for (IssueRequest r : requests) {
            if (r.getStudent().getUserId() == studentId) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) System.out.println("No requests found for student ID: " + studentId);
    }


    private IssueRequest findById(int requestId) {
        for (IssueRequest r : requests) {
            if (r.getRequestId() == requestId) {
                return r;
            }
        }
        System.out.println("Request not found: " + requestId);
        return null;
    }

    public List<IssueRequest> getAllRequests() {
        return requests;
    }

    public void loadRequests(List<IssueRequest> issueRequests) {
        this.requests = issueRequests;
    }
}
