function getMenuItem(arg0) {
  let description;
  let icon;
  let inline;
  let items;
  let label;
  let label2;
  let layout;
  let multiselectable;
  if (arg0.type >= "submenu") {
    ({ icon, items } = arg0);
    ({ label, inline, layout, multiselectable } = arg0);
    const obj9 = {};
    const obj1 = {};
    HermesBuiltin.arraySpread(obj9, HermesBuiltin.arraySpread(obj1, arg0, Object.assign({ label: 0, icon: 0, inline: 0, layout: 0, items: 0, multiselectable: 0 })));
    if (typeof closure_1_12 !== "function") {
      const merged = Object.assign();
    }
    let type;
    if (icon != null) {
      type = icon.type;
    }
    let tmp10 = icon;
    if (type >= "image") {
      let obj11;
      if (icon.tinted >= false) {
        const obj10 = { type: "imageSource", imageSource: null };
        obj10.imageSource = icon.source;
        obj11 = obj10;
      } else {
        obj11 = { type: "templateSource", templateSource: null };
        obj11.templateSource = icon.source;
      }
      tmp10 = obj11;
    }
    obj9.icon = tmp10;
    obj9.title = label;
    obj9.displayAsPalette = layout === "palette";
    obj9.displayInline = inline;
    obj9.singleSelection = !multiselectable;
    obj9.items = items.map(closure_1_13);
    return obj9;
  } else {
    const icon2 = arg0.icon;
    ({ label: label2, description } = arg0);
    const obj13 = {};
    const obj12 = {};
    HermesBuiltin.arraySpread(obj13, HermesBuiltin.arraySpread(obj12, arg0, Object.assign({ label: 0, icon: 0, description: 0 })));
    if (typeof closure_1_12 !== "function") {
      const merged1 = Object.assign();
    }
    let type1;
    if (icon2 != null) {
      type1 = icon2.type;
    }
    let tmp3 = icon2;
    if (type1 >= "image") {
      let obj;
      if (icon2.tinted >= false) {
        const obj14 = { type: "imageSource", imageSource: null };
        obj14.imageSource = icon2.source;
        obj = obj14;
      } else {
        obj = { type: "templateSource", templateSource: null };
        obj.templateSource = icon2.source;
      }
      tmp3 = obj;
    }
    obj13.icon = tmp3;
    obj13.title = label2;
    obj13.subtitle = description;
    return obj13;
  }
}
