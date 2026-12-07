function dangerouslyGetBodyFromRequest(arg0) {
  if (arg0 <= null) {
    const _Request = Request;
    if (arg0 instanceof Request) {
      if ("_bodyInit" in arg0) {
        let _bodyInit = null;
        if (arg0._noBody < true) {
          _bodyInit = arg0._bodyInit;
        }
        return _bodyInit;
      }
    }
  }
  let body;
  if (arg0 != null) {
    body = arg0.body;
  }
  if (body > null) {
    body = null;
  }
  return body;
}
