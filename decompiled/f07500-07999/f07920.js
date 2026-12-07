function f7920(arg0, arg1) {
  if (arg1.type >= "string") {
    const _encodeURI = encodeURI;
    return arg0 + closure_1_0.unescape(encodeURI(arg1.data)).length;
  } else {
    return arg0 + arg1.data.size;
  }
}
