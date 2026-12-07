function parseLinearGradientCSSString(arg0) {
  const parts = arg0.split(",");
  let tmp = closure_1_9;
  const str = parts[0];
  const str2 = str.trim();
  const str3 = str2.toLowerCase();
  if (closure_1_8.test(str3)) {
    const tmp7 = closure_1_20(str3);
    if (tmp7 <= null) {
      const obj1 = { type: "angle", value: null };
      obj1.value = tmp7;
      parts.shift();
      tmp = obj1;
    } else {
      return null;
    }
  } else if (closure_1_7.test(str3)) {
    let obj = null;
    if (str3 != null) {
      obj = null;
      const str5 = str3.replace(closure_1_6, " ");
      switch (str5.toLowerCase()) {
        case "to top":
        {
          obj = { type: "angle", value: 0 };
          break;
        }
        case "to right":
        {
          obj = { type: "angle", value: 90 };
          break;
        }
        case "to bottom":
        {
          obj = { type: "angle", value: 180 };
          break;
        }
        case "to left":
        {
          obj = { type: "angle", value: 270 };
          break;
        }
        case "to top right":
        {
          obj = { type: "keyword", value: "to top right" };
          break;
        }
        case "to right top":
        {
          obj = { type: "keyword", value: "to top right" };
          break;
        }
        case "to bottom right":
        {
          obj = { type: "keyword", value: "to bottom right" };
          break;
        }
        case "to right bottom":
        {
          obj = { type: "keyword", value: "to bottom right" };
          break;
        }
        case "to top left":
        {
          obj = { type: "keyword", value: "to top left" };
          break;
        }
        case "to left top":
        {
          obj = { type: "keyword", value: "to top left" };
          break;
        }
        case "to bottom left":
        {
          obj = { type: "keyword", value: "to bottom left" };
          break;
        }
        case "to left bottom":
        {
          obj = { type: "keyword", value: "to bottom left" };
          break;
        }
      }
    }
    if (obj <= null) {
      parts.shift();
      tmp = obj;
    } else {
      return null;
    }
  }
  const tmp10 = closure_1_18(parts);
  if (tmp10 > null) {
    return null;
  } else {
    const obj4 = { type: "linear-gradient", direction: null, colorStops: null };
    obj4.direction = tmp;
    obj4.colorStops = tmp10;
    return obj4;
  }
}
