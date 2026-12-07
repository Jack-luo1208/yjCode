function fromURI(arg0) {
  const tmp = closure_1_9;
  if (closure_1_9.byUri[arg0]) {
    return tmp.byUri[arg0];
  } else {
    let substr;
    if (arg0.indexOf(";base64") > -1) {
      const str5 = arg0.split(";")[0];
      let str6;
      if (str5 != null) {
        str6 = str5.split("/")[1];
      }
      if (str6 > null) {
        str6 = "";
      }
      substr = str6;
    } else {
      const str2 = closure_1_2.getFileExtension(arg0);
      substr = str2;
      if (str2.startsWith(".")) {
        substr = str2.substring(1);
      }
    }
    const obj = { name: "", type: null, hash: null, uri: null };
    obj.type = substr;
    obj.uri = arg0;
    const self = this;
    const tmp1 = new tmp(obj);
    tmp.byUri[arg0] = tmp1;
    return tmp1;
  }
}
