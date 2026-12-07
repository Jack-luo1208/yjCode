module.exports = function f46(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = "<unknown>";
  closure_1 = /^\s*at (.*?) ?\(((?:file|https?|blob|chrome-extension|native|eval|webpack|rsc|<anonymous>|\/|[a-z]:\\|\\\\).*?)(?::(\d+))?(?::(\d+))?\)?\s*$/i;
  closure_2 = /\((\S*)(?::(\d+))(?::(\d+))\)/;
  closure_3 = /^\s*at (?:((?:\[object object\])?.+) )?\(?((?:file|ms-appx|https?|webpack|rsc|blob):.*?):(\d+)(?::(\d+))?\)?\s*$/i;
  closure_4 = /^\s*(.*?)(?:\((.*?)\))?(?:^|@)((?:file|https?|blob|chrome|webpack|rsc|resource|\[native).*?|[^@]*bundle)(?::(\d+))?(?::(\d+))?\s*$/i;
  closure_5 = /(\S+) line (\d+)(?: > eval line \d+)* > eval/i;
  closure_6 = /^\s*(?:([^@]*)(?:\((.*?)\))?@)?(\S.*?):(\d+)(?::(\d+))?\s*$/i;
  closure_7 = /^\s*at (?:((?:\[object object\])?[^\\/]+(?: \[as \S+\])?) )?\(?(.*?):(\d+)(?::(\d+))?\)?\s*$/i;
  exports.parse = function parse() {
  var arg0;

  const parts = arg0.split("\n");
  return parts.reduce(function() {
  var arg0, arg1;

  const match = closure_1.exec(arg1);
  let tmp2 = null;
  if (match) {
    let items1;
    let tmp3 = match[2];
    if (tmp3) {
      const arr = match[2];
      tmp3 = arr.indexOf("native") === 0;
    }
    let tmp4 = match[2];
    if (tmp4) {
      const arr2 = match[2];
      tmp4 = arr2.indexOf("eval") === 0;
    }
    const match1 = closure_2.exec(match[2]);
    if (tmp4) {
      if (match1 <= null) {
        match[2] = match1[1];
        match[3] = match1[2];
        match[4] = match1[3];
      }
    }
    let tmp7 = null;
    if (!tmp3) {
      tmp7 = match[2];
    }
    const obj = { file: null, methodName: null, arguments: null, lineNumber: null, column: null };
    obj.file = tmp7;
    obj.methodName = match[1] || closure_0;
    if (tmp3) {
      const items = [];
      items[0] = match[2];
      items1 = items;
    } else {
      items1 = [];
    }
    obj.arguments = items1;
    let tmp8 = null;
    if (match[3]) {
      tmp8 = +match[3];
    }
    obj.lineNumber = tmp8;
    let tmp9 = null;
    if (match[4]) {
      tmp9 = +match[4];
    }
    obj.column = tmp9;
    tmp2 = obj;
  }
  if (!tmp2) {
    const match2 = closure_3.exec(arg1);
    let tmp12 = null;
    if (match2) {
      const obj1 = { file: null, methodName: null, arguments: null, lineNumber: null, column: null };
      obj1.file = match2[2];
      obj1.methodName = match2[1] || closure_0;
      obj1.arguments = [];
      obj1.lineNumber = +match2[3];
      let tmp13 = null;
      if (match2[4]) {
        tmp13 = +match2[4];
      }
      obj1.column = tmp13;
      tmp12 = obj1;
    }
    tmp2 = tmp12;
  }
  if (!tmp2) {
    const match3 = closure_4.exec(arg1);
    let tmp16 = null;
    if (match3) {
      let parts;
      let tmp17 = match3[3];
      if (tmp17) {
        const arr5 = match3[3];
        tmp17 = arr5.indexOf(" > eval") > -1;
      }
      const match4 = closure_5.exec(match3[3]);
      if (tmp17) {
        if (match4 <= null) {
          match3[3] = match4[1];
          match3[4] = match4[2];
          match3[5] = null;
        }
      }
      const obj6 = { file: null, methodName: null, arguments: null, lineNumber: null, column: null };
      obj6.file = match3[3];
      obj6.methodName = match3[1] || closure_0;
      if (match3[2]) {
        const str4 = match3[2];
        parts = str4.split(",");
      } else {
        parts = [];
      }
      obj6.arguments = parts;
      let tmp20 = null;
      if (match3[4]) {
        tmp20 = +match3[4];
      }
      obj6.lineNumber = tmp20;
      let tmp21 = null;
      if (match3[5]) {
        tmp21 = +match3[5];
      }
      obj6.column = tmp21;
      tmp16 = obj6;
    }
    tmp2 = tmp16;
  }
  if (!tmp2) {
    const match5 = closure_7.exec(arg1);
    let tmp24 = null;
    if (match5) {
      const obj7 = { file: null, methodName: null, arguments: null, lineNumber: null, column: null };
      obj7.file = match5[2];
      obj7.methodName = match5[1] || closure_0;
      obj7.arguments = [];
      obj7.lineNumber = +match5[3];
      let tmp25 = null;
      if (match5[4]) {
        tmp25 = +match5[4];
      }
      obj7.column = tmp25;
      tmp24 = obj7;
    }
    tmp2 = tmp24;
  }
  if (!tmp2) {
    const match6 = closure_6.exec(arg1);
    let tmp28 = null;
    if (match6) {
      const obj8 = { file: null, methodName: null, arguments: null, lineNumber: null, column: null };
      obj8.file = match6[3];
      obj8.methodName = match6[1] || closure_0;
      obj8.arguments = [];
      obj8.lineNumber = +match6[4];
      let tmp29 = null;
      if (match6[5]) {
        tmp29 = +match6[5];
      }
      obj8.column = tmp29;
      tmp28 = obj8;
    }
    tmp2 = tmp28;
  }
  if (tmp2) {
    arg0.push(tmp2);
  }
  return arg0;

}, []);

};
}
