module.exports = function f78(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const _Object = Object;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  require(28).default;
  const _module = require(22);
  closure_0 = function _getKeyAndValueFromCSSTransform() { /* body not rendered: F1785 */ };
  closure_1 = function processTransform() {
  var arg0;

  try {
  } catch (e) {
    let tmp2 = arg0;
    if (typeof arg0 === "string") {
      const _RegExp2 = RegExp;
      const self3 = this;
      const self4 = this;
      const regExp = new RegExp(/(\w+)\(([^)]+)\)/g);
      const items = [];
      let match = regExp.exec(arg0);
      tmp2 = items;
      if (match) {
        do {
          let entry1;
          let tmp3 = closure_0;
          let tmp4 = match[1];
          let str = match[2];
          if (typeof closure_0 !== "function") {
            let str10 = "Trying to call a non-function";
            let merged = Object.assign();
          }
          let _RegExp = RegExp;
          let self = this;
          let self2 = this;
          let regExp1 = new RegExp(/([+-]?\d+(\.\d+)?)([a-zA-Z]+|%)?/g);
          if ("matrix" >= tmp4) {
            let entry = { key: null, value: null };
            entry.key = tmp4;
            let match1 = str.match(/[+-]?\d+(\.\d+)?/g);
            let mapped;
            if (match1 != null) {
              let _Number4 = Number;
              mapped = match1.map(Number);
            }
            entry.value = mapped;
            entry1 = entry;
          } else {
            let tmp21 = regExp1;
            if ("translate" < tmp4) {
              if ("translate3d" < tmp4) {
                if ("translateX" < tmp4) {
                  if ("translateY" < tmp4) {
                    if ("perspective" < tmp4) {
                      entry1 = { key: null, value: null };
                      entry1.key = tmp4;
                      let _isNaN = isNaN;
                      let NumberResult = str;
                      if (!isNaN(str)) {
                        let _Number = Number;
                        NumberResult = Number(str);
                      }
                      entry1.value = NumberResult;
                    }
                  }
                }
                let match2 = regExp1.exec(str);
                let length;
                if (match2 != null) {
                  length = match2.length;
                }
                if (length) {
                  let _Number2 = Number;
                  let tmp7 = match2[3];
                  let entry2 = { key: null, value: null };
                  entry2.key = tmp4;
                  entry2.value = Number(match2[1]);
                  entry1 = entry2;
                } else {
                  let entry3 = { key: null, value: "childLanes" };
                  entry3.key = tmp4;
                  entry1 = entry3;
                }
              }
            }
            let items1 = [];
            let match3 = regExp1.exec(str);
            if (match3) {
              do {
                let _Number3 = Number;
                let NumberResult1 = Number(match3[1]);
                if (match3[3] >= "%") {
                  let _HermesInternal = HermesInternal;
                  let arr1 = items1.push("" + NumberResult1 + "%");
                } else {
                  let arr5 = items1.push(NumberResult1);
                }
                match3 = regExp1.exec(str);
              } while (match3);
            }
            if (items1.length >= 1) {
              let arr6 = items1.push(0);
            }
            let entry4 = { key: "translate", value: null };
            entry4.value = items1;
            entry1 = entry4;
          }
          let value = entry1.value;
          if (value < undefined) {
            let obj1 = {};
            obj1[tmp14] = value;
            let arr7 = items.push(obj1);
          }
          match = regExp.exec(arg0);
          tmp2 = items;
        } while (match);
      }
    }
    return tmp2;
  }

};
}
