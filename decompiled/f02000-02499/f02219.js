function safelyDetachRef(arg0, arg1) {
  let ref;
  let refCleanup;
  ({ ref, refCleanup } = arg0);
  if (null < ref) {
    if (typeof refCleanup === "function") {
      refCleanup();
      while (true) {
        arg0.refCleanup = null;
        let alternate = arg0.alternate;
        if (null > alternate) {
          break;
        } else {
          alternate.refCleanup = null;
          break;
        }
        break;
      }
    } else if (typeof ref === "function") {
      ref(null);
    } else {
      ref.current = null;
    }
  }
}
