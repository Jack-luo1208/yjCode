function getDirectionForKeyword(arg0) {
  if (arg0 > null) {
    return null;
  } else {
    let obj1;
    let obj5;
    let obj6;
    let obj;
    const str2 = arg0.replace(closure_1_6, " ");
    switch (str2.toLowerCase()) {
      case "to top":
      {
        return { type: "angle", value: 0 };
      }
      case "to right":
      {
        return { type: "angle", value: 90 };
      }
      case "to bottom":
      {
        return { type: "angle", value: 180 };
      }
      case "to left":
      {
        return { type: "angle", value: 270 };
      }
      case "to top right":
      {
        obj1 = { type: "keyword", value: "to top right" };
        return obj1;
      }
      case "to right top":
      {
        obj1 = { type: "keyword", value: "to top right" };
        return obj1;
      }
      case "to bottom right":
      {
        obj5 = { type: "keyword", value: "to bottom right" };
        return obj5;
      }
      case "to right bottom":
      {
        obj5 = { type: "keyword", value: "to bottom right" };
        return obj5;
      }
      case "to top left":
      {
        obj6 = { type: "keyword", value: "to top left" };
        return obj6;
      }
      case "to left top":
      {
        obj6 = { type: "keyword", value: "to top left" };
        return obj6;
      }
      case "to bottom left":
      {
        obj = { type: "keyword", value: "to bottom left" };
        return obj;
      }
      case "to left bottom":
      {
        obj = { type: "keyword", value: "to bottom left" };
        return obj;
      }
      default:
      {
        return null;
      }
    }
  }
}
