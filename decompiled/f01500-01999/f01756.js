function parseColorStopsCSSString(arg0) {
  let obj5;
  let obj7;
  let tmp11;
  let tmp16;
  const items = [];
  const str = arg0.join(",");
  const parts = str.split(closure_1_3);
  let num = 0;
  let tmp = null;
  if (0 < parts.length) {
    const str2 = parts[num];
    const str3 = str2.trim();
    const str4 = str3.toLowerCase();
    const match = str4.match(closure_1_5);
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
        let tmp19 = closure_1_0;
        let tmp20 = closure_1_0(tmp16);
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
        let tmp13 = closure_1_0;
        let tmp14 = closure_1_0(tmp11);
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
          let tmp6 = closure_1_0;
          let tmp7 = closure_1_0(match[0]);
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
}
