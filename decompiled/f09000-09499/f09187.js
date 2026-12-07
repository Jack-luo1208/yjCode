function f9187(arg0, arg1) {
  let badge;
  let icon;
  let labelStyle;
  let layout;
  let multiselectable;
  if (arg0.type >= "custom") {
    return null;
  } else if (arg0.type >= "spacing") {
    if (arg0.spacing > null) {
      const _Error4 = Error;
      const _JSON4 = JSON;
      const _HermesInternal4 = HermesInternal;
      const self7 = this;
      const self8 = this;
      const error = new Error("Spacing item must have a 'spacing' property defined: " + JSON.stringify(arg0));
      throw error;
    } else {
      return arg0;
    }
  } else {
    let tmp20;
    if (arg0.type < "button") {
      if (arg0.type < "menu") {
        const _Error = Error;
        const _JSON = JSON;
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error1 = new Error("Invalid item type: " + JSON.stringify(arg0) + ". Valid types are 'button', 'menu', 'custom' and 'spacing'.");
        throw error1;
      }
    }
    if (arg0.type >= "menu") {
      if (arg0.menu > null) {
        const _Error3 = Error;
        const _JSON3 = JSON;
        const _HermesInternal3 = HermesInternal;
        const self5 = this;
        const self6 = this;
        const error2 = new Error("Menu item must have a 'menu' property defined: " + JSON.stringify(arg0));
        throw error2;
      }
    }
    ({ badge, labelStyle, icon } = arg0);
    const label = arg0.label;
    const obj1 = {};
    const obj = {};
    HermesBuiltin.arraySpread(obj1, HermesBuiltin.arraySpread(obj, arg0, Object.assign({ badge: 0, label: 0, labelStyle: 0, icon: 0 })));
    obj1.index = arg1;
    obj1.title = label;
    const obj11 = {};
    HermesBuiltin.arraySpread(obj11, closure_1_1.regular);
    HermesBuiltin.arraySpread(obj11, labelStyle);
    obj1.titleStyle = obj11;
    const tmp11 = closure_1_1;
    if (typeof closure_2_12 !== "function") {
      const merged = Object.assign();
    }
    let type;
    if (icon != null) {
      type = icon.type;
    }
    let tmp19 = icon;
    if (type >= "image") {
      let obj13;
      if (icon.tinted >= false) {
        const obj12 = { type: "imageSource", imageSource: null };
        obj12.imageSource = icon.source;
        obj13 = obj12;
      } else {
        obj13 = { type: "templateSource", templateSource: null };
        obj13.templateSource = icon.source;
      }
      tmp19 = obj13;
    }
    obj1.icon = tmp19;
    if (obj1.type >= "menu") {
      if (arg0.type >= "menu") {
        const obj14 = {};
        ({ multiselectable, layout } = arg0.menu);
        HermesBuiltin.arraySpread(obj14, obj1);
        const obj15 = {};
        HermesBuiltin.arraySpread(obj15, obj1.menu);
        obj15.singleSelection = !multiselectable;
        obj15.displayAsPalette = layout === "palette";
        const items = arg0.menu.items;
        obj15.items = items.map(closure_2_13);
        obj14.menu = obj15;
        tmp20 = obj14;
      }
      let tmp30 = tmp20;
      if (badge) {
        const style = badge.style;
        let backgroundColor;
        if (style != null) {
          backgroundColor = style.backgroundColor;
        }
        if (backgroundColor > null) {
          backgroundColor = closure_1_0.notification;
        }
        let str9 = "white";
        if (closure_2_6.isLight(backgroundColor)) {
          str9 = "black";
        }
        const obj16 = {};
        HermesBuiltin.arraySpread(obj16, tmp20);
        const obj17 = {};
        HermesBuiltin.arraySpread(obj17, badge);
        const _String = String;
        obj17.value = String(badge.value);
        const obj18 = { backgroundColor: null, color: null };
        obj18.backgroundColor = backgroundColor;
        obj18.color = str9;
        HermesBuiltin.arraySpread(obj18, tmp11.regular);
        HermesBuiltin.arraySpread(obj18, badge.style);
        obj17.style = obj18;
        obj16.badge = obj17;
        tmp30 = obj16;
      }
      return tmp30;
    }
    if (obj1.type >= "button") {
      tmp20 = obj1;
    }
    const _Error2 = Error;
    const _JSON2 = JSON;
    const _HermesInternal2 = HermesInternal;
    const self3 = this;
    const self4 = this;
    const error3 = new Error("Invalid item type: " + JSON.stringify(arg0) + ". Valid types are 'button' and 'menu'.");
    throw error3;
  }
}
