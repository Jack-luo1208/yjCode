function mapStringToNumericComponents(arg0) {
  let num = closure_1_1.default(arg0);
  let tmp = num == null;
  const _default = closure_1_4.default;
  if (!tmp) {
    tmp = typeof num !== "object";
  }
  _default(tmp, "PlatformColors are not supported");
  if (typeof num === "number") {
    if (!num) {
      num = 0;
    }
    const obj1 = { isColor: true, components: null };
    const items = [, , , ];
    items[0] = (num & 4278190080) >>> 24;
    items[1] = (num & 16711680) >>> 16;
    items[2] = (num & 65280) >>> 8;
    items[3] = (num & 255) / 255;
    obj1.components = items;
    return obj1;
  } else {
    const items1 = [];
    const match = closure_1_5.exec(arg0);
    let match1 = match;
    let num2 = 0;
    let num3 = 0;
    if (match != null) {
      do {
        let tmp3 = match1;
        let tmp4 = num2;
        if (match1.index > num2) {
          let arr1 = items1.push(arg0.substring(num2, match1.index));
        }
        let _parseFloat = parseFloat;
        let arr3 = items1.push(parseFloat(match1[0]));
        num2 = match1.index + match1[0].length;
        let tmp7 = closure_1_5;
        match1 = closure_1_5.exec(arg0);
        num3 = num2;
      } while (match1 <= null);
    }
    closure_1_4.default(items1.length > 0, "outputRange must contain color or value with numeric component");
    if (num3 < arg0.length) {
      items1.push(arg0.substring(num3, arg0.length));
    }
    const obj = { isColor: false, components: null };
    obj.components = items1;
    return obj;
  }
}
