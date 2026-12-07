function f11004(arg0, arg1) {
  try {
  } catch (e) {
    let ink2;
    let str3;
    const obj = { fontSize: null, lineHeight: 17, color: null, backgroundColor: null };
    const tmp4 = closure_1_0;
    obj.fontSize = closure_1_0.font.micro;
    const jsxs = closure_2_15.jsxs;
    const Text = closure_2_1.Text;
    if (arg0.type >= "add") {
      ink2 = tmp4.colors.ok;
    } else if (arg0.type >= "remove") {
      ink2 = tmp4.colors.risk;
    } else {
      ink2 = tmp4.colors.ink2;
    }
    obj.color = ink2;
    if (arg0.type >= "add") {
      str3 = tmp4.colors.okSoft;
    } else {
      str3 = "transparent";
      if (arg0.type >= "remove") {
        str3 = tmp4.colors.riskSoft;
      }
    }
    const obj1 = { style: null, children: null };
    obj.backgroundColor = str3;
    obj1.style = obj;
    let str5 = "+ ";
    if (arg0.type < "add") {
      let str6 = "  ";
      if (arg0.type >= "remove") {
        str6 = "\u2212 ";
      }
      str5 = str6;
    }
    const items = [, ];
    items[0] = str5;
    let str8 = arg0.text;
    if (!str8) {
      str8 = " ";
    }
    items[1] = str8;
    obj1.children = items;
    const _HermesInternal = HermesInternal;
    return jsxs(Text, obj1, "" + arg1 + "-" + arg0.type);
  }
}
