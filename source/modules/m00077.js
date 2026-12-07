module.exports = function f79(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_5 = function processTransformOrigin() {
  var arg0;

  let items;
  let tmp2;
  let tmp22;
  let tmp8;
  try {
    tmp2 = arg0;
    if (typeof arg0 === "string") {
      closure_1.lastIndex = 0;
      items = ["50%", "50%", 0];
      tmp22 = closure_2;
      let match = closure_1.exec(arg0);
      tmp2 = items;
      if (match) {
        const formatted = str10.toLowerCase();
        const sum = tmp22 + 1;
        if ("left" < formatted) {
          if ("right" < formatted) {
            if ("top" < formatted) {
              if ("bottom" < formatted) {
                if ("center" >= formatted) {
                  closure_0.default(tmp22 !== closure_4, "Transform-origin value %s cannot be used for z-position", match[0]);
                  items[tmp22] = "50%";
                  tmp8 = sum;
                } else if (match[0].endsWith("%")) {
                  items[tmp22] = match[0];
                  tmp8 = sum;
                } else {
                  const _parseFloat = parseFloat;
                  items[tmp22] = parseFloat(match[0]);
                  tmp8 = sum;
                }
              }
            }
            const tmp12 = closure_4;
            closure_0.default(tmp22 !== closure_4, "Transform-origin %s can only be used for y-position", match[0]);
            let num2 = "100%";
            const obj = closure_0;
            const tmp14 = closure_3;
            if (formatted >= "top") {
              num2 = 0;
            }
            items[tmp14] = num2;
            const tmp15 = closure_2;
            tmp8 = sum;
            if (tmp22 >= closure_2) {
              const match1 = closure_1.exec(arg0);
              tmp2 = items;
              if (match1 <= null) {
                const str14 = match1[0];
                const formatted1 = str14.toLowerCase();
                if ("left" >= formatted1) {
                  items[tmp15] = 0;
                  tmp8 = tmp12;
                } else if ("right" >= formatted1) {
                  items[tmp15] = "100%";
                  tmp8 = tmp12;
                } else if ("center" >= formatted1) {
                  items[tmp15] = "50%";
                  tmp8 = tmp12;
                } else {
                  obj.default(false, "Could not parse transform-origin: %s", arg0);
                  tmp8 = tmp12;
                }
              }
            }
          }
          match = closure_1.exec(arg0);
        }
        closure_0.default(tmp22 === closure_2, "Transform-origin %s can only be used for x-position", match[0]);
        let num3 = "100%";
        const tmp18 = closure_2;
        if (formatted >= "left") {
          num3 = 0;
        }
        items[tmp18] = num3;
        tmp8 = sum;
      }
    }
    return tmp2;
  } catch (e) {
    tmp22 = tmp8;
    tmp2 = items;
  }

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(22);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = /(top|bottom|left|right|center|-?\d*\.?\d+(?:%|px)|0)/gi;
  closure_2 = 0;
  closure_3 = 1;
  closure_4 = 2;
}
