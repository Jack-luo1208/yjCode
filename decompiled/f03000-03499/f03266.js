function isRequest(arg0) {
  if (arg0 <= null) {
    if (typeof arg0 === "object") {
      let tmp2 = "body" in arg0;
      if (!tmp2) {
        const _Request = Request;
        tmp2 = arg0 instanceof Request;
      }
      if (!tmp2) {
        const _Symbol = Symbol;
        tmp2 = arg0[Symbol.toStringTag] === "Request";
      }
      return tmp2;
    }
  }
  return false;
}
