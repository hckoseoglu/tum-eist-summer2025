package eist.shippingmicroservice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/shipping/")
public class ShippingController {

    List<String> shippingList = new ArrayList<>();

    @PostMapping("makeShipping")
    public String makeShipping(@RequestParam String shipping) {
        shippingList.add(shipping);
        return "Shipping is added to records";
    }

    //TODO: check correct mapping type and end point from ShippingClient to fill mapping information. Then return shippingList instance instead of wrongList.
    @GetMapping("shippingRecord")
    public List<String> shippingRecord() {
        return shippingList;
    }

}
