function parseRadialGradientCSSString(arg0) {
  let tmp2 = closure_1_11;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_1_12);
  const parts = arg0.split(closure_1_3);
  const str = parts[0];
  const items = [];
  const str2 = str.trim();
  HermesBuiltin.applyArguments(parts, 0);
  const parts1 = str2.split(closure_1_4);
  let flag = false;
  let flag2 = false;
  let flag3 = false;
  let tmp6 = closure_1_10;
  let flag4 = false;
  let flag5 = false;
  let flag6 = false;
  let tmp7 = obj;
  let point = closure_1_11;
  let tmp8 = closure_1_10;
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
  const tmp37 = closure_1_18(items);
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
}
