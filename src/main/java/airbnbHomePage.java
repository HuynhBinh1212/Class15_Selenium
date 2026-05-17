import org.openqa.selenium.By;

public class airbnbHomePage {
    //Locator 1
    By byLnkHome = By.xpath("//a[@aria-label='Airbnb homepage']");

    //Locator 2
    By byLnkHomes = By.linkText("Homes");

    //Locator 3
    By byLnkExperiences = By.linkText("experiences");

    //Locator 4
    By byBtnMenu = By.xpath("//button[contains(@aria-label,'Main navigation menu')]");

    //Locator 5
    By byDivWhere = By.xpath("//div[@class='f67r5k6 atm_mk_h2mmj6 atm_wq_cs5v99 atm_vy_1osqo2v atm_jb_idpfg4 atm_ks_zryt35 f8h9euk atm_l8_115qw9y dir dir-ltr']");

    //Locator 6
    By byDivWhen = By.xpath("//div[@class='f67r5k6 atm_mk_h2mmj6 atm_l8_1ieir7h atm_wq_cs5v99 atm_vy_1osqo2v atm_jb_idpfg4 atm_ks_zryt35 dir dir-ltr']");

    //Locator 7
    By byDivAddGuest = By.xpath("//div[contains(text(),'Add guests')]");

    //Locator8
    By byBtnIncrease = By.xpath(" //button[contains(@aria-label,'Increase Adults')]");

    //Locator 9
    By byBtnDecrease = By.xpath("//button[contains(@aria-label,'Decrease Adults')]");

    //Locator 10
    By byDivGroups = By.xpath("(//div[@role='group'])[2]");

    //Locator 11
    By byDivCartTitle = By.xpath("//div[.='Townhouse in Quận Hoàn Kiếm']");

    //Locator 12
    By bySpanLoaiNoiO = By.xpath("(//span[contains(@class,'a8jt5op atm_3f_idpfg4 atm_7h_hxbz6r atm_7i_ysn8ba atm_e2_t94yts atm_ks_zryt35 atm_l8_idpfg4 atm_mk_stnw88 atm_vv_1q9ccgz atm_vy_t94yts dir dir-ltr')][normalize-space()='1 bedroom'])[1]");

    //Locator 13
    By byDivGia = By.xpath("(//div[@data-testid='price-availability-row'][@class='pi11895 atm_h3_lh1qj6 pquyp1l atm_da_cbdd7d dir dir-ltr'])[1]");

    //Locator 14
    By bySpanDiaDiem = By.xpath("(//span[contains(text(),'4 hours')])[1]");


}
