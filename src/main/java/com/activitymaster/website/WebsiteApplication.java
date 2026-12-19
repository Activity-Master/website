package com.activitymaster.website;

import com.guicedee.client.IGuiceContext;
import com.jwebmp.core.base.angular.client.annotations.angular.NgApp;
import com.jwebmp.core.base.angular.modules.services.base.EnvironmentModule;
import com.jwebmp.core.base.angular.services.NGApplication;
import com.jwebmp.plugins.fontawesome5pro.FontAwesome5ProPageConfigurator;
import com.jwebmp.core.base.html.Script;
import com.jwebmp.webawesome.components.WebAwesomePageConfigurator;

@NgApp(value = "am-website", bootComponent = WebsiteBoot.class)
public class WebsiteApplication extends NGApplication<WebsiteApplication> {
    public WebsiteApplication() {
        WebAwesomePageConfigurator.setWaKitCode("7fb1940849d240bb");
        // Keep the default Web Awesome theme and site palette when the kit adds its preset.
        getHead().add(new Script<>().addAttribute("type", "module").setText("""
                document.documentElement.classList.remove('wa-theme-awesome');
                document.getElementById('wa-custom-style')?.remove();
                """));
        addAttribute("class", "wa-palette-bright wa-brand-purple");
        getOptions().setTitle("Activity Master - Reactive Canonical Data Manager");
        FontAwesome5ProPageConfigurator.setKitCode("28394571bc");
        IGuiceContext.get(EnvironmentModule.class).getEnvironmentOptions().setProduction(true);
    }
}
