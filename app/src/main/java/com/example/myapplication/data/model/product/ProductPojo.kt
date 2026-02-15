package com.example.myapplication.data.model.product

data class ProductPojo(
    val id: Int? = null,
    val title: String? = null,
    val description: String? = null,
    val category: String? = null,
    val price: Double? = null,
    val discountPercentage: Double? = null,
    val rating: Double? = null,
    val stock: Int? = null,
    val tags: List<String>? = null,
    val brand: String? = null,
    val sku: String? = null,
    val weight: Int? = null,
    val dimensions: Dimensions? = null,
    val warrantyInformation: String? = null,
    val shippingInformation: String? = null,
    val availabilityStatus: String? = null,
    val reviews: List<Review>? = null,
    val returnPolicy: String? = null,
    val minimumOrderQuantity: Int? = null,
    val meta: Meta? = null,
    val images: List<String>? = null,
    val thumbnail: String? = null
) {
    data class Dimensions(
        val width: Double? = null,
        val height: Double? = null,
        val depth: Double? = null
    )

    data class Review(
        val rating: Int? = null,
        val comment: String? = null,
        val date: String? = null,
        val reviewerName: String? = null,
        val reviewerEmail: String? = null
    )

    data class Meta(
        val createdAt: String? = null,
        val updatedAt: String? = null,
        val barcode: String? = null,
        val qrCode: String? = null
    )
} /*
*  {    {
      "id": 23,
      "title": "Eggs",
      "description": "Fresh eggs, a versatile ingredient for baking, cooking, or breakfast.",
      "category": "groceries",
      "price": 2.99,
      "discountPercentage": 11.05,
      "rating": 2.53,
      "stock": 9,
      "tags": [
        "dairy"
      ],
      "sku": "GRO-BRD-EGG-023",
      "weight": 2,
      "dimensions": {
        "width": 11.42,
        "height": 7.44,
        "depth": 16.95
      },
      "warrantyInformation": "1 week warranty",
      "shippingInformation": "Ships in 1 week",
      "availabilityStatus": "In Stock",
      "reviews": [
        {
          "rating": 3,
          "comment": "Disappointing product!",
          "date": "2025-04-30T09:41:02.053Z",
          "reviewerName": "Penelope King",
          "reviewerEmail": "penelope.king@x.dummyjson.com"
        },
        {
          "rating": 3,
          "comment": "Poor quality!",
          "date": "2025-04-30T09:41:02.053Z",
          "reviewerName": "Eleanor Tyler",
          "reviewerEmail": "eleanor.tyler@x.dummyjson.com"
        },
        {
          "rating": 4,
          "comment": "Very pleased!",
          "date": "2025-04-30T09:41:02.053Z",
          "reviewerName": "Benjamin Foster",
          "reviewerEmail": "benjamin.foster@x.dummyjson.com"
        }
      ],
      "returnPolicy": "No return policy",
      "minimumOrderQuantity": 32,
      "meta": {
        "createdAt": "2025-04-30T09:41:02.053Z",
        "updatedAt": "2025-04-30T09:41:02.053Z",
        "barcode": "3478638588469",
        "qrCode": "https://cdn.dummyjson.com/public/qr-code.png"
      },
      "images": [
        "https://cdn.dummyjson.com/product-images/groceries/eggs/1.webp"
      ],
      "thumbnail": "https://cdn.dummyjson.com/product-images/groceries/eggs/thumbnail.webp"
    }
* */