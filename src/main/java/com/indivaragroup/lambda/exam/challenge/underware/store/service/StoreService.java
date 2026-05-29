package com.indivaragroup.lambda.exam.challenge.underware.store.service;

import com.indivaragroup.lambda.exam.challenge.underware.store.model.Product;

import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

public class StoreService {

    public void run() {
        List<Product> productList = List.of(
                new Product("Brief Classic Cotton", "Segitiga", 45000, "XL", true),
                new Product("Boxer Trunk Premium", "Belalai", 89000, "XL", false),
                new Product("Bikini Summer", "Tipis", 199000, "M", true),
                new Product("One-Piece Swimsuit", "Tipis", 249000, "L", false),
                new Product("Sport Bra", "Tebal", 150000, "M", true)
        );

        System.out.println("\n======== SKENARIO PRIA (BAGUS) =========");
        menScenario(productList);

        System.out.println("\n======= SKENARIO WANITA (RENA) ========");
        womenScenario(productList);
    }

    private void menScenario(List<Product> products) {
        System.out.println("Step 1 - Bagus melihat-lihat produk di etalase:");
        Consumer<List<Product>> displayProducts = productList ->
                productList.forEach(product -> System.out.println("- " + product.getName() + " - Rp. " + product.getPrice()));
        displayProducts.accept(products);

        System.out.println("\nStep 2 - Bagus bingung memilih model Segitiga atau Belalai:");
        Predicate<Product> isSegitigaOrBelalai = product ->
                product.getCategory().equalsIgnoreCase("Segitiga") ||
                        product.getCategory().equalsIgnoreCase("Belalai");

        List<Product> filteredOptions = products.stream()
                .filter(isSegitigaOrBelalai)
                .collect(Collectors.toList());
        displayProducts.accept(filteredOptions);

        System.out.println("\nStep 3 - Bagus memvalidasi pilihan Model Segitiga dengan ukuran XL:");
        BiPredicate<Product, String> isValidModelAndSize = (product, size) ->
                product.getCategory().equalsIgnoreCase("Segitiga") &&
                        product.getSize().equalsIgnoreCase(size);

        Product modelSegitiga = products.get(0);
        Product modelBelalai = products.get(1);
        System.out.println("Apakah Celana Segitiga berukuran XL? " + isValidModelAndSize.test(modelSegitiga, "XL"));

        System.out.println("\nStep 4 - Bagus mengecek informasi harga Model Segitiga:");
        Function<Product, String> getPriceInfo = product -> "Rp." + product.getPrice();
        System.out.println("Info Harga: " + getPriceInfo.apply(modelSegitiga));

        System.out.println("\nStep 5 - Bagus membandingkan harga Model Segitiga dan Belalai:");
        BiFunction<Product, Product, String> comparePrice = (product1, product2) -> {
            int difference = Math.abs(product1.getPrice() - product2.getPrice());
            return "Selisih harga antara " + product1.getName() + " dan " + product2.getName() + " adalah Rp." + difference;
        };
        System.out.println(comparePrice.apply(modelSegitiga, modelBelalai));

        System.out.println("\nStep 6 - Bagus memprediksi tren harga:");
        Predicate<Product> isTrending = Product::isTrending;
        System.out.println("Apakah harga " + modelSegitiga.getName() + " cenderung naik? " + isTrending.test(modelSegitiga));

        System.out.println("\nStep 7 - Bagus memutuskan membeli Model Belalai:");
        Supplier<Product> finalDecision = () -> modelBelalai;
        Consumer<Product> processPurchase = product ->
                System.out.println("Struk: Bagus berhasil membeli " + product.getName() + " seharga Rp " + product.getPrice());

        processPurchase.accept(finalDecision.get());
    }

    private void womenScenario(List<Product> products) {
        System.out.println("Step 1 - Rena memfilter etalase khusus produk berbahan tipis:");
        Predicate<Product> isThinMaterial = product -> product.getCategory().equalsIgnoreCase("Tipis");

        Function<List<Product>, List<Product>> filterThinProducts = productList ->
                productList.stream()
                        .filter(isThinMaterial)
                        .collect(Collectors.toList());

        List<Product> thinProducts = filterThinProducts.apply(products);
        thinProducts.forEach(product -> System.out.println("- Ditemukan: " + product.getName()));

        System.out.println("\nStep 2 - Pemilik toko memberikan saran:");
        BiConsumer<Product, String> storeRecommendation = (product, reason) ->
                System.out.println("Saran Toko: \"Lebih baik ambil " + product.getName() + ", karena " + reason + "\"");

        Product recommendedProduct = thinProducts.get(1);
        storeRecommendation.accept(recommendedProduct, "bahannya sangat nyaman dan ringan.");

        System.out.println("\nStep 3 - Rena setuju dengan saran dan mengambil produk:");
        Supplier<Product> chosenProduct = () -> recommendedProduct;
        Consumer<Product> takeProduct = product ->
                System.out.println("Rena mengambil produk: " + product.getName());

        Product productToBuy = chosenProduct.get();
        takeProduct.accept(productToBuy);

        System.out.println("\nStep 4 - Rena bertanya harga di kasir:");
        Function<Product, Integer> getPrice = Product::getPrice;
        Consumer<String> displayPrice = System.out::println;

        Integer finalPrice = getPrice.apply(productToBuy);
        displayPrice.accept("Kasir: \"Harganya Rp." + finalPrice + " ya kak.\"");
    }
}