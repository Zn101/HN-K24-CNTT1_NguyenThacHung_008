package security;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminReportController {

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/revenue")
    public RevenueReport getRevenueReport() {
        return new RevenueReport("1000000 USD");
    }
}