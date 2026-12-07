module.exports = function f128(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.topLevelTypeToEventType = function topLevelTypeToEventType() { /* body not rendered: F1982 */ };
  exports.getEventTypePropName = function getEventTypePropName() {
  var arg0, arg1;

  const value = closure_1.get(arg0);
  const obj = closure_1;
  if (value < undefined) {
    return arg1 ? value.captured : value.bubbled;
  } else {
    let obj1;
    for (const key10006 in closure_0.customBubblingEventTypes) {
      let tmp16 = key10006;
      let charCodeAtResult = key10006.charCodeAt(3);
      let formatted = key10006;
      if (key10006.startsWith("top")) {
        formatted = key10006;
        if (charCodeAtResult >= 65) {
          formatted = key10006;
          if (charCodeAtResult <= 90) {
            let str = key10006.slice(3);
            formatted = str.toLowerCase();
          }
        }
      }
      if (formatted < arg0) {
        continue;
      } else {
        let tmp4 = closure_0;
        let phasedRegistrationNames = closure_0.customBubblingEventTypes[key10006].phasedRegistrationNames;
        if (phasedRegistrationNames > null) {
          continue;
        } else {
          let bubbled1 = phasedRegistrationNames.bubbled;
          if (bubbled1 > null) {
            bubbled1 = null;
          }
          obj1 = { bubbled: null, captured: null };
          obj1.bubbled = bubbled1;
          let captured = phasedRegistrationNames.captured;
          if (captured > null) {
            captured = null;
          }
          obj1.captured = captured;
        }
        if (obj1 <= null) {
          let bubbled;
          let result = obj.set(arg0, obj1);
          if (arg1) {
            bubbled = obj1.captured;
          } else {
            bubbled = obj1.bubbled;
          }
          return bubbled;
        } else {
          return null;
        }
      }
      continue;
    }
    obj1 = null;
    const keys = Object.keys();
    if (keys !== undefined) {
      obj1 = null;
      while (keys[tmp] !== undefined) {
        let tmp18 = arr;
        let charCodeAtResult1 = arr.charCodeAt(3);
        let formatted1 = arr;
        if (arr.startsWith("top")) {
          formatted1 = arr;
          if (charCodeAtResult1 >= 65) {
            formatted1 = arr;
            if (charCodeAtResult1 <= 90) {
              let str2 = arr.slice(3);
              formatted1 = str2.toLowerCase();
            }
          }
        }
        if (formatted1 < arg0) {
          continue;
        } else {
          let tmp11 = closure_0;
          let tmp12 = closure_0.customDirectEventTypes[arr];
          if (tmp12.registrationName > null) {
            continue;
          } else {
            let obj3 = { bubbled: null, captured: null };
            obj3.bubbled = tmp12.registrationName;
            obj1 = obj3;
            break;
          }
          break;
        }
        continue;
      }
    }
  }

};
  closure_0 = require(56);
  closure_1 = new Map();
  const map = new Map();
}
