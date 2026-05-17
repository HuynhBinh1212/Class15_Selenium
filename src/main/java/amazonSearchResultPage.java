import org.openqa.selenium.By;

public class amazonSearchResultPage {
//locator 1
    By byLnkItem = By.linkText("adidas-Womens-Grand-Court-Black/dp/B07DBLLCM5/ref=sr_1_14?crid=383X925D1QKGT&amp;dib=eyJ2IjoiMSJ9.yWpnyMGm360SDvBD1VTWFKwFeTbePy0_jX86FrcZs1Utccpek_8FRXAY8ZPmpREpDSH5Mz5fHx5jTwr8OjOHdFjHMge9CtUiDvznuRyryMdR_fSvSiqbpvZbhLT46rOy7GPCC1zLaWCuXbPZcc1j8-t4LSHBrL4FCAz-L_eEtUGC2jr1eFlq-AmRsUj7L6T0Lq1RyEoJyu5B8RLUjkxb0FSn1I9Wi8B9oK1d2gHuYS2BgqtvcMx1HgAPXTT9iCCrh1ZP1ge0P_K3VZCWii4X8PuwGtRrmDJAumb3xI__R1o.g4WshDafVSuKqcXN6g-FYkXK-8l4H8hNGBJRcv8Ehdo&amp;dib_tag=se&amp;keywords=adidas&amp;qid=1778399958&amp;sprefix=%2Caps%2C344&amp;sr=8-14");

//locator 2
    By byLblPrice = By.xpath("//div[@class='s-widget-container s-spacing-small s-widget-container-height-small celwidget slot=MAIN template=SEARCH_RESULTS widgetId=search-results_15']//div[@class='a-section aok-inline-block']");

//locator 3
    By byLblPriceCurrent = By.xpath("(//span[@class='a-price'])[13]");

//locator 4
    By byTxtSearchBox = By.id("twotabsearchtextbox");

//locator 5
    By byLnkNavCart = By.linkText("gp/cart/view.html?ref_=nav_cart");

//Locator 6
    By byLnkItemHaveTxt = By.xpath("//div[@id='CardInstanceJke98fbZQ28acRoMOG4zqg']//div[@class='a-section a-spacing-small _Zmx1a_gridRowOne_1t0zL']//div[@class='a-section a-spacing-none _Zmx1a_quadrantContainer_3TMqG _Zmx1a_rightQuadrant_PI01n']");

//Locator 7
    By byBtnSize = By.xpath("//button[@id='a-autoid-60-announce']");

//Locator 8
    By byLnkTitleItem = By.linkText("adidas-Originals-Superstar-Sneaker-White/dp/B07T38SSBC/ref=sr_1_28?crid=1X6XLUTNHUKUL&amp;dib=eyJ2IjoiMSJ9.yWpnyMGm360SDvBD1VTWFEtOlXIoE5yLvznWBJver7pEalWsfrtIRaCT_UZcQ-6bzwTLt0UCfis68NxJAtLEasnIVlZPIvSo9BWw_UBrOlC7f5jN3Oue1L0R7Ij3DJBne9VxkgBGMvaNCqk2AVRF4uwBuWv_oXJUVapxvYhAM9NWsNSNHn4V6k1NmfGyO9hcvCdQ5gO0j1rotw_Km0LTCGc-Bl4B5dcMsgQvKL6O4DI7deP03frXUxSDhTTYcE2PlQuej21192NtM7GfnMFqPFxzy3KptqpNd9TwQGhRjeE.V36hBImGAh1dHG5c9pLqrc0EUST9BisBZWIilv7f8q8&amp;dib_tag=se&amp;keywords=adidas&amp;qid=1779011168&amp;sprefix=%2Caps%2C430&amp;sr=8-28");

//Locator 9
    By byTxtDelivery = By.xpath("//div[@class='s-widget-container s-spacing-small s-widget-container-height-small celwidget slot=MAIN template=SEARCH_RESULTS widgetId=search-results_18']//div[@class='a-row a-color-base udm-primary-delivery-message']/div[@class='a-column a-span12']/span[@class='a-text-bold']");

//Locator 10
    By byTxtAdidas = By.xpath("//span[@class='a-size-base-plus a-color-base'][normalize-space()='adidas']");

//Locator 11
    By byTxtH2 = By.xpath("//div[@class='s-no-outline']/h2[@class='a-size-medium-plus a-spacing-none a-color-base a-text-bold']");

//Locator 12
    By byTxtMan = By.xpath("//span[text()='Men']");

//Locator 13
    By byTxtResult = By.xpath("//div[@class='sg-col-inner']/h2/span[1]");
}
