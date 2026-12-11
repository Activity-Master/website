package com.activitymaster.website;

import com.guicedee.client.IGuiceContext;
import com.jwebmp.core.base.angular.client.annotations.angular.NgApp;
import com.jwebmp.core.base.angular.modules.services.base.EnvironmentModule;
import com.jwebmp.core.base.angular.services.NGApplication;
import com.jwebmp.core.base.html.Link;
import com.jwebmp.plugins.fontawesome5pro.FontAwesome5ProPageConfigurator;
import com.jwebmp.core.base.html.Script;
import com.jwebmp.webawesome.components.WebAwesomePageConfigurator;

@NgApp(value = "am-website", bootComponent = WebsiteBoot.class)
public class WebsiteApplication extends NGApplication<WebsiteApplication> {
    public WebsiteApplication() {
        WebAwesomePageConfigurator.setBasePath("/webawesome/");
        addAttribute("data-webawesome", "/webawesome/");
        addAttribute("class", "wa-palette-bright wa-brand-purple");
        getHead().add(new Link<>()
                .setTag("link")
                .addAttribute("rel", "stylesheet")
                .addAttribute("href", "/webawesome/styles/webawesome.css"));
        getHead().add(new Link<>()
                .setTag("link")
                .addAttribute("rel", "stylesheet")
                .addAttribute("href", "/webawesome/styles/color/palettes/bright.css"));
        getHead().add(new Script<>("/webawesome-icons.js", "module"));
        getOptions().setTitle("Activity Master - Reactive Canonical Data Manager");
        FontAwesome5ProPageConfigurator.setKitCode("28394571bc");
        IGuiceContext.get(EnvironmentModule.class).getEnvironmentOptions().setProduction(true);
    }
}
