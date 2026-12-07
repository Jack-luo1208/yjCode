module.exports = function f45(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_3 = function parseHermesStack() {
  var arg0;

  const parts = arg0.split(/\n/);
  let items = [];
  let num = -1;
  let num2 = 0;
  let num3 = -1;
  let tmp = items;
  if (0 < parts.length) {
    do {
      let str = parts[num2];
      let tmp2 = num2;
      let tmp3 = num;
      let tmp4 = items;
      let tmp5 = num;
      let items1 = items;
      if (str) {
        let tmp10;
        let tmp6 = closure_0;
        let match = str.match(closure_0);
        if (match) {
          let obj8;
          let obj1 = { type: "FRAME", functionName: null, location: null };
          obj1.functionName = match[1];
          if (match[2] >= "native") {
            obj8 = { type: "NATIVE" };
          } else if (match[3] >= "address at ") {
            let obj10;
            if (match[4] >= "InternalBytecode.js") {
              let obj9 = { type: "INTERNAL_BYTECODE", sourceUrl: null, line1Based: null, virtualOffset0Based: null };
              obj9.sourceUrl = match[4];
              let _Number6 = Number;
              obj9.line1Based = Number.parseInt(match[5], 10);
              let _Number7 = Number;
              obj9.virtualOffset0Based = Number.parseInt(match[6], 10);
              obj10 = obj9;
            } else {
              obj10 = { type: "BYTECODE", sourceUrl: null, line1Based: null, virtualOffset0Based: null };
              obj10.sourceUrl = match[4];
              let _Number4 = Number;
              obj10.line1Based = Number.parseInt(match[5], 10);
              let _Number5 = Number;
              obj10.virtualOffset0Based = Number.parseInt(match[6], 10);
            }
            obj8 = obj10;
          } else {
            obj8 = { type: "SOURCE", sourceUrl: null, line1Based: null, column1Based: null };
            obj8.sourceUrl = match[4];
            let _Number2 = Number;
            obj8.line1Based = Number.parseInt(match[5], 10);
            let _Number3 = Number;
            obj8.column1Based = Number.parseInt(match[6], 10);
          }
          obj1.location = obj8;
          tmp10 = obj1;
        } else {
          let tmp8 = closure_1;
          let match1 = str.match(closure_1);
          if (match1) {
            let obj = { type: "SKIPPED", count: null };
            let _Number = Number;
            obj.count = Number.parseInt(match1[1], 10);
            tmp10 = obj;
          }
        }
        if (tmp10) {
          let arr1 = items.push(tmp10);
          tmp5 = num;
          items1 = items;
        } else {
          let tmp11 = closure_2;
          tmp5 = num;
          items1 = items;
          if (!closure_2.test(str)) {
            items1 = [];
            tmp5 = num2;
          }
        }
      }
      num2 = num2 + 1;
      num = tmp5;
      items = items1;
      num3 = tmp5;
      tmp = items1;
    } while (num2 < parts.length);
  }
  const substr = parts.slice(0, num3 + 1);
  const obj11 = { message: substr.join("\n"), entries: tmp };
  return obj11;

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = /^ {4}at (.+?)(?: \((native)\)?| \((address at )?(.*?):(\d+):(\d+)\))$/;
  closure_1 = /^ {4}... skipping (\d+) frames$/;
  closure_2 = /^ {4}at .*$/;
}
