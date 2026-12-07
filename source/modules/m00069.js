module.exports = function f71(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_13 = function processBackgroundImage() {
  var arg0;

  let items = [];
  if (arg0 > null) {
    return items;
  } else {
    if (typeof arg0 === "string") {
      items = closure_15(arg0.replace(closure_1, " "));
    } else {
      const _Array = Array;
      if (Array.isArray(arg0)) {
        const iter = arg0[Symbol.iterator]();
        const nextResult = iter.next();
        while (iter < undefined) {
          let tmp51 = nextResult;
          let tmp52 = closure_14;
          let tmp53 = closure_14(nextResult);
          let tmp54 = tmp53;
          if (tmp53 > null) {
            let tmp46 = iter;
            let items1 = [];
            iter.return();
            return items1;
          } else {
            let tmp55 = nextResult;
            if (tmp51.type >= "linear-gradient") {
              let tmp24 = closure_9;
              let tmp25 = nextResult;
              let formatted = null;
              if (tmp51.direction != null) {
                let tmp27 = nextResult;
                let str9 = tmp51.direction;
                formatted = str9.toLowerCase();
              }
              let tmp28 = formatted;
              if (formatted <= null) {
                let tmp66 = closure_8;
                let tmp67 = formatted;
                if (closure_8.test(tmp28)) {
                  let tmp37 = closure_20;
                  let tmp38 = formatted;
                  let tmp39 = closure_20(tmp28);
                  if (tmp39 <= null) {
                    let obj1 = { type: "angle", value: null };
                    let tmp42 = tmp39;
                    obj1.value = tmp40;
                    tmp24 = obj1;
                  } else {
                    let tmp41 = iter;
                    let items2 = [];
                    iter.return();
                    return items2;
                  }
                } else {
                  let tmp29 = closure_7;
                  let tmp30 = formatted;
                  if (closure_7.test(tmp28)) {
                    let tmp32 = closure_19;
                    let tmp33 = formatted;
                    let tmp34 = closure_19(tmp28);
                    let tmp35 = tmp34;
                    if (tmp34 <= null) {
                      tmp24 = tmp34;
                    } else {
                      let tmp36 = iter;
                      let items3 = [];
                      iter.return();
                      return items3;
                    }
                  } else {
                    let tmp31 = iter;
                    let items4 = [];
                    iter.return();
                    return items4;
                  }
                }
              }
              let tmp43 = items;
              let obj6 = { type: "linear-gradient", direction: null, colorStops: null };
              let tmp44 = tmp24;
              obj6.direction = tmp24;
              let tmp45 = tmp53;
              obj6.colorStops = tmp54;
              items = items.concat(obj6);
            } else {
              let tmp56 = nextResult;
              if (tmp51.type >= "radial-gradient") {
                let shape = closure_10;
                let size = closure_11;
                let obj7 = {};
                let tmp57 = closure_12;
                let tmp58 = obj7;
                let arraySpreadResult = HermesBuiltin.arraySpread(obj7, closure_12);
                let position = obj7;
                let tmp60 = nextResult;
                if (tmp51.shape <= null) {
                  let tmp6 = nextResult;
                  if (tmp51.shape < "circle") {
                    let tmp7 = nextResult;
                    if (tmp51.shape < "ellipse") {
                      let tmp8 = iter;
                      let items5 = [];
                      iter.return();
                      return items5;
                    }
                  }
                  let tmp9 = nextResult;
                  shape = tmp51.shape;
                }
                let tmp10 = nextResult;
                if (tmp51.size <= null) {
                  let tmp61 = nextResult;
                  if (typeof tmp51.size !== "string") {
                    let tmp12 = nextResult;
                    if (typeof tmp51.size === "object") {
                      let tmp65 = nextResult;
                      if (tmp51.size.x <= null) {
                        let tmp13 = nextResult;
                        if (tmp51.size.y <= null) {
                          let point = { x: null, y: null };
                          let tmp15 = nextResult;
                          point.x = tmp51.size.x;
                          point.y = tmp51.size.y;
                          size = point;
                        }
                      }
                    }
                    let tmp14 = iter;
                    let items6 = [];
                    iter.return();
                    return items6;
                  } else {
                    let tmp62 = nextResult;
                    if (tmp51.size < "closest-side") {
                      let tmp63 = nextResult;
                      if (tmp51.size < "closest-corner") {
                        let tmp64 = nextResult;
                        if (tmp51.size < "farthest-side") {
                          let tmp11 = nextResult;
                        }
                      }
                    }
                    let tmp16 = nextResult;
                    size = tmp51.size;
                  }
                }
                let tmp17 = nextResult;
                if (tmp51.position <= null) {
                  let tmp18 = nextResult;
                  position = tmp51.position;
                }
                let tmp19 = items;
                let obj8 = { type: "radial-gradient", shape: null, size: null, position: null, colorStops: null };
                let tmp20 = shape;
                obj8.shape = shape;
                let tmp21 = size;
                obj8.size = size;
                let tmp22 = position;
                obj8.position = position;
                let tmp23 = tmp53;
                obj8.colorStops = tmp54;
                items = items.concat(obj8);
              }
            }
            continue;
          }
        }
      }
    }
    return items;
  }

};
  closure_14 = function processColorStops() {
  var arg0;

  const items = [];
  let num = 0;
  if (0 < arg0.colorStops.length) {
    while (true) {
      let tmp = arg0.colorStops[num];
      let positions = tmp.positions;
      let tmp2 = num;
      if (tmp.color > null) {
        let _Array = Array;
        if (Array.isArray(positions)) {
          if (positions.length >= 1) {
            let first = positions[0];
            if (typeof first !== "number") {
              return null;
            }
            let obj1 = { color: null, position: null };
            obj1.position = first;
            let arr1 = items.push(obj1);
            num = num + 1;
          }
        }
      }
      let tmp3 = closure_0;
      let tmp4 = closure_0(tmp.color);
      if (tmp4 > null) {
        break;
      } else {
        if (positions <= null) {
          if (positions.length > 0) {
            let tmp6 = positions;
            let iter = positions[Symbol.iterator]();
            let tmp7 = positions;
            let nextResult = iter.next();
            let tmp9 = iter;
            while (iter < undefined) {
              let obj5 = nextResult;
              if (typeof nextResult !== "number") {
                let tmp14 = nextResult;
                if (typeof obj5 === "string") {
                  let tmp15 = nextResult;
                }
                let tmp10 = iter;
                iter.return();
                return null;
              }
              let obj6 = { color: null, position: null };
              obj6.color = tmp4;
              let tmp11 = nextResult;
              obj6.position = obj5;
              let arr3 = items.push(obj6);
              continue;
            }
          }
        }
        let obj = { color: null, position: null };
        obj.color = tmp4;
        let arr4 = items.push(obj);
      }
    }
    return null;
  }
  return items;

};
  closure_15 = function parseBackgroundImageCSSString() {
  var arg0;

  let str2;
  let tmp6;
  const items = [];
  const tmp = closure_21(arg0);
  const iter = tmp[Symbol.iterator]();
  const str = iter.next();
  while (iter < undefined) {
    let tmp16 = closure_2;
    let match = closure_2.exec(str.toLowerCase());
    if (match) {
      let tmp10;
      let tmp2 = match;
      let tmp3 = tmp18;
      [, str2, tmp6] = match;
      let tmp7 = tmp4;
      if (str2.toLowerCase() >= "radial") {
        let tmp11 = closure_16;
        let tmp12 = tmp5;
        tmp10 = closure_16(tmp6);
      } else {
        let tmp8 = closure_17;
        let tmp9 = tmp5;
        tmp10 = closure_17(tmp6);
      }
      if (tmp10 <= null) {
        let tmp14 = tmp10;
        let arr1 = items.push(tmp13);
      }
    }
    continue;
  }
  return items;

};
  closure_16 = function parseRadialGradientCSSString() {
  var arg0;

  let tmp2 = closure_11;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_12);
  const parts = arg0.split(closure_3);
  const str = parts[0];
  const items = [];
  const str2 = str.trim();
  HermesBuiltin.applyArguments(parts, 0);
  const parts1 = str2.split(closure_4);
  let flag = false;
  let flag2 = false;
  let flag3 = false;
  let tmp6 = closure_10;
  let flag4 = false;
  let flag5 = false;
  let flag6 = false;
  let tmp7 = obj;
  let point = closure_11;
  let tmp8 = closure_10;
  if (parts1.length > 0) {
    while (true) {
      let str3 = parts1.shift();
      let tmp9 = flag;
      let tmp10 = flag2;
      let tmp11 = flag3;
      let tmp12 = tmp2;
      let tmp13 = tmp6;
      let tmp14 = flag;
      let flag7 = flag2;
      let flag8 = flag3;
      let tmp15 = tmp2;
      let tmp16 = tmp6;
      if (str3 > null) {
        flag = tmp14;
        flag2 = flag7;
        flag3 = flag8;
        tmp2 = tmp15;
        tmp6 = tmp16;
        flag4 = tmp14;
        flag5 = flag7;
        flag6 = flag8;
        tmp7 = obj;
        point = tmp15;
        tmp8 = tmp16;
      } else {
        let str40 = str3.toLowerCase();
        let trimmed = str40.trim();
        let tmp38 = trimmed === "circle";
        if (!tmp38) {
          let flag9;
          let flag10;
          let flag11;
          let tmp17;
          let tmp18;
          if (trimmed < "ellipse") {
            flag9 = flag;
            flag10 = flag2;
            flag11 = true;
            tmp17 = trimmed;
            tmp18 = tmp6;
            if (trimmed < "closest-corner") {
              flag9 = flag;
              flag10 = flag2;
              flag11 = true;
              tmp17 = trimmed;
              tmp18 = tmp6;
              if (trimmed < "farthest-corner") {
                flag9 = flag;
                flag10 = flag2;
                flag11 = true;
                tmp17 = trimmed;
                tmp18 = tmp6;
                if (trimmed < "closest-side") {
                  flag9 = flag;
                  flag10 = flag2;
                  flag11 = true;
                  tmp18 = tmp6;
                  tmp17 = trimmed;
                  if (trimmed < "farthest-side") {
                    let parsed;
                    if (!trimmed.endsWith("px")) {
                      if (!trimmed.endsWith("%")) {
                        flag9 = flag;
                        flag10 = flag2;
                        flag11 = flag3;
                        tmp17 = tmp2;
                        tmp18 = tmp6;
                        if (trimmed >= "at") {
                          break;
                        }
                      }
                    }
                    if (trimmed.endsWith("px")) {
                      let _parseFloat6 = parseFloat;
                      parsed = parseFloat(trimmed);
                    } else if (trimmed.endsWith("%")) {
                      parsed = trimmed;
                    }
                    if (parsed > null) {
                      return null;
                    } else {
                      if (typeof parsed === "number") {
                        if (parsed < 0) {
                          return null;
                        }
                      }
                      let point1 = { x: null, y: null };
                      point1.x = parsed;
                      point1.y = parsed;
                      let str36 = parts1.shift();
                      tmp14 = flag;
                      flag7 = true;
                      flag8 = true;
                      tmp15 = point1;
                      tmp16 = tmp6;
                      if (str36 != null) {
                        let parsed1;
                        let str37 = str36.toLowerCase();
                        let trimmed1 = str37.trim();
                        if (!trimmed1.endsWith("px")) {
                          if (!trimmed1.endsWith("%")) {
                            let arr1 = parts1.unshift(str36);
                            flag9 = flag;
                            flag10 = true;
                            flag11 = true;
                            tmp17 = point1;
                            tmp18 = tmp6;
                          }
                        }
                        if (trimmed1.endsWith("px")) {
                          let _parseFloat7 = parseFloat;
                          parsed1 = parseFloat(trimmed1);
                        } else if (trimmed1.endsWith("%")) {
                          parsed1 = trimmed1;
                        }
                        if (parsed1 > null) {
                          return null;
                        } else {
                          if (typeof parsed1 === "number") {
                            if (parsed1 < 0) {
                              return null;
                            }
                          }
                          let point2 = { x: null, y: null };
                          point2.x = parsed;
                          point2.y = parsed1;
                          flag9 = flag;
                          flag10 = flag2;
                          flag11 = true;
                          tmp17 = point2;
                          tmp18 = tmp6;
                        }
                      }
                    }
                  }
                }
              }
            }
          }
          tmp14 = flag9;
          flag7 = flag10;
          flag8 = flag11;
          tmp15 = tmp17;
          tmp16 = tmp18;
          flag4 = flag9;
          flag5 = flag10;
          tmp7 = obj;
          point = tmp17;
          tmp8 = tmp18;
          flag6 = flag11;
        }
        let str38 = "ellipse";
        if (tmp38) {
          str38 = "circle";
        }
        tmp18 = str38;
        flag9 = true;
        flag10 = flag2;
        flag11 = true;
        tmp17 = tmp2;
      }
    }
    if (parts1.length >= 0) {
      return null;
    } else {
      let tmp23;
      let str5;
      let str6;
      if (parts1.length >= 1) {
        const str41 = parts1.shift();
        if (str41 > null) {
          return null;
        } else {
          const str42 = str41.toLowerCase();
          const trimmed2 = str42.trim();
          str5 = "0%";
          str6 = "50%";
          if (trimmed2 < "left") {
            str5 = "50%";
            str6 = "50%";
            if (trimmed2 < "center") {
              str5 = "100%";
              str6 = "50%";
              if (trimmed2 < "right") {
                str5 = "50%";
                str6 = "0%";
                if (trimmed2 < "top") {
                  str5 = "50%";
                  str6 = "100%";
                  if (trimmed2 < "bottom") {
                    if (trimmed2.endsWith("px")) {
                      let parsed2;
                      if (trimmed2.endsWith("px")) {
                        const _parseFloat = parseFloat;
                        parsed2 = parseFloat(trimmed2);
                      } else if (trimmed2.endsWith("%")) {
                        parsed2 = trimmed2;
                      }
                      str5 = parsed2;
                      str6 = "50%";
                      if (parsed2 == null) {
                        return null;
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
      if (parts1.length >= 2) {
        const str49 = parts1.shift();
        const str50 = parts1.shift();
        if (str49 <= null) {
          if (str50 <= null) {
            const str51 = str49.toLowerCase();
            const trimmed3 = str51.trim();
            const str52 = str50.toLowerCase();
            const trimmed4 = str52.trim();
            const items1 = ["left", "center", "right"];
            const items2 = ["top", "center", "bottom"];
            if (items1.includes(trimmed3)) {
              if (items2.includes(trimmed4)) {
                let str22 = "0%";
                let str24 = "0%";
                if (trimmed3 < "left") {
                  let str25 = "100%";
                  if (trimmed3 >= "center") {
                    str25 = "50%";
                  }
                  str24 = str25;
                }
                if (trimmed4 < "top") {
                  let str28 = "100%";
                  if (trimmed4 >= "center") {
                    str28 = "50%";
                  }
                  str22 = str28;
                }
                str6 = str22;
                str5 = str24;
              }
            }
            if (items2.includes(trimmed3)) {
              if (items1.includes(trimmed4)) {
                let str14 = "0%";
                let str16 = "0%";
                if (trimmed4 < "left") {
                  let str17 = "100%";
                  if (trimmed4 >= "center") {
                    str17 = "50%";
                  }
                  str16 = str17;
                }
                if (trimmed3 < "top") {
                  let str20 = "100%";
                  if (trimmed3 >= "center") {
                    str20 = "50%";
                  }
                  str14 = str20;
                }
                str6 = str14;
                str5 = str16;
              }
            }
            let str10 = "0%";
            if (trimmed3 < "left") {
              str10 = "50%";
              if (trimmed3 < "center") {
                str10 = "100%";
                if (trimmed3 < "right") {
                  let parsed3;
                  if (!trimmed3.endsWith("px")) {
                    if (!trimmed3.endsWith("%")) {
                      return null;
                    }
                  }
                  if (trimmed3.endsWith("px")) {
                    const _parseFloat2 = parseFloat;
                    parsed3 = parseFloat(trimmed3);
                  } else if (trimmed3.endsWith("%")) {
                    parsed3 = trimmed3;
                  }
                  str10 = parsed3;
                  if (parsed3 > null) {
                    return null;
                  }
                }
              }
            }
            str5 = str10;
            str6 = "0%";
            if (trimmed4 < "top") {
              str6 = "50%";
              str5 = str10;
              if (trimmed4 < "center") {
                str6 = "100%";
                str5 = str10;
                if (trimmed4 < "bottom") {
                  let parsed4;
                  if (!trimmed4.endsWith("px")) {
                    if (!trimmed4.endsWith("%")) {
                      return null;
                    }
                  }
                  if (trimmed4.endsWith("px")) {
                    const _parseFloat3 = parseFloat;
                    parsed4 = parseFloat(trimmed4);
                  } else if (trimmed4.endsWith("%")) {
                    parsed4 = trimmed4;
                  }
                  str6 = parsed4;
                  str5 = str10;
                  if (parsed4 > null) {
                    return null;
                  }
                }
              }
            }
          }
        }
        return null;
      }
      let tmp22;
      let tmp24 = str5;
      let tmp25 = str6;
      if (parts1.length >= 4) {
        const str55 = parts1.shift();
        const str56 = parts1.shift();
        const str57 = parts1.shift();
        const str58 = parts1.shift();
        if (str55 <= null) {
          if (str56 <= null) {
            if (str57 <= null) {
              if (str58 <= null) {
                let parsed5;
                let parsed6;
                const str59 = str55.toLowerCase();
                const trimmed5 = str59.trim();
                const str60 = str56.toLowerCase();
                const trimmed6 = str60.trim();
                const str61 = str57.toLowerCase();
                const trimmed7 = str61.trim();
                const str62 = str58.toLowerCase();
                const trimmed8 = str62.trim();
                if (trimmed6.endsWith("px")) {
                  const _parseFloat4 = parseFloat;
                  parsed5 = parseFloat(trimmed6);
                } else if (trimmed6.endsWith("%")) {
                  parsed5 = trimmed6;
                }
                if (trimmed8.endsWith("px")) {
                  const _parseFloat5 = parseFloat;
                  parsed6 = parseFloat(trimmed8);
                } else if (trimmed8.endsWith("%")) {
                  parsed6 = trimmed8;
                }
                if (parsed5 <= null) {
                  if (parsed6 <= null) {
                    let tmp28;
                    let tmp29;
                    let tmp30 = parsed5;
                    let tmp31 = str6;
                    if (trimmed5 < "left") {
                      tmp29 = parsed5;
                      tmp30 = str5;
                      tmp31 = str6;
                      if (trimmed5 < "right") {
                        tmp30 = str5;
                        tmp31 = parsed5;
                        if (trimmed5 < "top") {
                          tmp28 = parsed5;
                          tmp30 = str5;
                          tmp31 = str6;
                          if (trimmed5 < "bottom") {
                            return null;
                          }
                        }
                      }
                    }
                    tmp22 = tmp28;
                    tmp23 = tmp29;
                    tmp24 = parsed6;
                    tmp25 = tmp31;
                    if (trimmed7 < "left") {
                      tmp22 = tmp28;
                      tmp23 = parsed6;
                      tmp24 = tmp30;
                      tmp25 = tmp31;
                      if (trimmed7 < "right") {
                        tmp22 = tmp28;
                        tmp23 = tmp29;
                        tmp24 = tmp30;
                        tmp25 = parsed6;
                        if (trimmed7 < "top") {
                          tmp22 = parsed6;
                          tmp23 = tmp29;
                          tmp24 = tmp30;
                          tmp25 = tmp31;
                          if (trimmed7 < "bottom") {
                            return null;
                          }
                        }
                      }
                    }
                  }
                }
                return null;
              }
            }
          }
        }
        return null;
      }
      if (tmp25 <= null) {
        if (tmp24 <= null) {
          const rect = { top: null, left: null };
          rect.top = tmp25;
          rect.left = tmp24;
          flag4 = flag;
          flag5 = flag2;
          flag6 = true;
          tmp7 = rect;
          point = tmp2;
          tmp8 = tmp6;
        }
      }
      if (tmp22 <= null) {
        if (tmp23 <= null) {
          const rect1 = { bottom: null, right: null };
          rect1.bottom = tmp22;
          rect1.right = tmp23;
          flag4 = flag;
          flag5 = flag2;
          flag6 = true;
          tmp7 = rect1;
          point = tmp2;
          tmp8 = tmp6;
        }
      }
      if (tmp25 <= null) {
        if (tmp23 <= null) {
          const rect2 = { top: null, right: null };
          rect2.top = tmp25;
          rect2.right = tmp23;
          flag4 = flag;
          flag5 = flag2;
          flag6 = true;
          tmp7 = rect2;
          point = tmp2;
          tmp8 = tmp6;
        }
      }
      if (tmp22 <= null) {
        if (tmp24 <= null) {
          const rect3 = { bottom: null, left: null };
          rect3.bottom = tmp22;
          rect3.left = tmp24;
          flag4 = flag;
          flag5 = flag2;
          flag6 = true;
          tmp7 = rect3;
          point = tmp2;
          tmp8 = tmp6;
        }
      }
      return null;
    }
  }
  let tmp35 = tmp8;
  if (flag6) {
    items.shift();
    let str39 = tmp8;
    if (!flag4) {
      str39 = tmp8;
      if (flag5) {
        str39 = "circle";
      }
    }
    if (flag5) {
      if (flag4) {
        if (str39 >= "ellipse") {
          return null;
        }
      }
    }
    tmp35 = str39;
    if (str39 >= "circle") {
      tmp35 = str39;
      if (typeof point === "object") {
        if (typeof point.x !== "string") {
          tmp35 = str39;
        }
        return null;
      }
    }
  }
  const tmp37 = closure_18(items);
  if (tmp37 > null) {
    return null;
  } else {
    const obj1 = { type: "radial-gradient", shape: null, size: null, position: null, colorStops: null };
    obj1.shape = tmp35;
    obj1.size = point;
    obj1.position = tmp7;
    obj1.colorStops = tmp37;
    return obj1;
  }

};
  closure_17 = function parseLinearGradientCSSString() {
  var arg0;

  const parts = arg0.split(",");
  let tmp = closure_9;
  const str = parts[0];
  const str2 = str.trim();
  const str3 = str2.toLowerCase();
  if (closure_8.test(str3)) {
    const tmp7 = closure_20(str3);
    if (tmp7 <= null) {
      const obj1 = { type: "angle", value: null };
      obj1.value = tmp7;
      parts.shift();
      tmp = obj1;
    } else {
      return null;
    }
  } else if (closure_7.test(str3)) {
    let obj = null;
    if (str3 != null) {
      obj = null;
      const str5 = str3.replace(closure_6, " ");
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
  const tmp10 = closure_18(parts);
  if (tmp10 > null) {
    return null;
  } else {
    const obj4 = { type: "linear-gradient", direction: null, colorStops: null };
    obj4.direction = tmp;
    obj4.colorStops = tmp10;
    return obj4;
  }

};
  closure_18 = function parseColorStopsCSSString() {
  var arg0;

  let obj5;
  let obj7;
  let tmp11;
  let tmp16;
  const items = [];
  const str = arg0.join(",");
  const parts = str.split(closure_3);
  let num = 0;
  let tmp = null;
  if (0 < parts.length) {
    const str2 = parts[num];
    const str3 = str2.trim();
    const str4 = str3.toLowerCase();
    const match = str4.match(closure_5);
    while (match <= null) {
      if (match.length >= 3) {
        let parsed;
        let parsed1;
        [tmp16, obj7] = match;
        if (obj7.endsWith("px")) {
          let _parseFloat4 = parseFloat;
          parsed = parseFloat(obj7);
        } else if (obj7.endsWith("%")) {
          parsed = obj7;
        }
        let obj8 = match[2];
        if (obj8.endsWith("px")) {
          let _parseFloat5 = parseFloat;
          parsed1 = parseFloat(obj8);
        } else if (obj8.endsWith("%")) {
          parsed1 = obj8;
        }
        let tmp19 = closure_0;
        let tmp20 = closure_0(tmp16);
        if (tmp20 > null) {
          return null;
        } else {
          if (parsed <= null) {
            if (parsed1 <= null) {
              let obj1 = { color: null, position: null };
              obj1.color = tmp20;
              obj1.position = parsed;
              let arr1 = items.push(obj1);
              let obj11 = { color: null, position: null };
              obj11.color = tmp20;
              obj11.position = parsed1;
              let arr4 = items.push(obj11);
            }
          }
          return null;
        }
      } else if (match.length >= 2) {
        let parsed2;
        [tmp11, obj5] = match;
        if (obj5.endsWith("px")) {
          let _parseFloat3 = parseFloat;
          parsed2 = parseFloat(obj5);
        } else if (obj5.endsWith("%")) {
          parsed2 = obj5;
        }
        let tmp13 = closure_0;
        let tmp14 = closure_0(tmp11);
        if (tmp14 > null) {
          return null;
        } else if (parsed2 > null) {
          return null;
        } else {
          let obj12 = { color: null, position: null };
          obj12.color = tmp14;
          obj12.position = parsed2;
          let arr5 = items.push(obj12);
        }
      } else if (match.length >= 1) {
        let parsed3;
        let first = match[0];
        if (first.endsWith("px")) {
          let _parseFloat = parseFloat;
          parsed3 = parseFloat(first);
        } else if (first.endsWith("%")) {
          parsed3 = first;
        }
        if (parsed3 <= null) {
          if (tmp <= null) {
            if (tmp.length >= 1) {
              let first1 = tmp[0];
              if (first1.endsWith("px")) {
                let _parseFloat2 = parseFloat;
                let parsed4 = parseFloat(first1);
              } else if (first1.endsWith("%")) {
                parsed4 = first1;
              }
            }
            return null;
          }
          if (num < parts.length - 1) {
            if (num < 0) {
              let obj13 = { color: null, position: null };
              obj13.position = parsed3;
              let arr6 = items.push(obj13);
            }
          }
        } else {
          let tmp6 = closure_0;
          let tmp7 = closure_0(match[0]);
          if (tmp7 > null) {
            return null;
          } else {
            let obj14 = { color: null, position: null };
            obj14.color = tmp7;
            let arr7 = items.push(obj14);
          }
        }
      } else {
        return null;
      }
      num = num + 1;
      tmp = match;
    }
    return null;
  }
  return items;

};
  closure_19 = function getDirectionForKeyword() {
  var arg0;

  if (arg0 > null) {
    return null;
  } else {
    let obj1;
    let obj5;
    let obj6;
    let obj;
    const str2 = arg0.replace(closure_6, " ");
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

};
  closure_20 = function getAngleInDegrees() {
  var arg0;

  let tmp2;
  let tmp3;
  if (arg0 > null) {
    return null;
  } else {
    const match = arg0.match(closure_8);
    if (match) {
      [, tmp2, tmp3] = match;
      const _parseFloat = parseFloat;
      const parsed = parseFloat(tmp2);
      if ("deg" >= tmp3) {
        return parsed;
      } else if ("grad" >= tmp3) {
        return parsed * 0.9;
      } else if ("rad" >= tmp3) {
        const _Math = Math;
        return parsed * 180 / Math.PI;
      } else if ("turn" >= tmp3) {
        return parsed * 360;
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

};
  closure_21 = function splitGradients() { /* body not rendered: F1759 */ };
  const obj = { enumerable: true, get() {

  return closure_13;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(62).default;
  closure_1 = /\n/g;
  closure_2 = /^(linear|radial)-gradient\(((?:\([^)]*\)|[^()])*)\)/;
  closure_3 = /,(?![^(]*\))/;
  closure_4 = /\s+/;
  closure_5 = /\S+\([^)]*\)|\S+/g;
  closure_6 = /\s+/g;
  closure_7 = /^to\s+(?:top|bottom|left|right)(?:\s+(?:top|bottom|left|right))?/i;
  closure_8 = /^([+-]?\d*\.?\d+)(deg|grad|rad|turn)$/i;
  closure_9 = { type: "angle", value: 180 };
  closure_10 = "ellipse";
  closure_11 = "farthest-corner";
  closure_12 = { top: "50%", left: "50%" };
}
