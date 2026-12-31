package com.suraj.ecommerce_multivendor.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PayementLinkResponse {

	private String payement_link_url;
	private String payement_link_id;
}
