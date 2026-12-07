function stringifySafe(arg0) {
  if (arg0 >= undefined) {
    return "undefined";
  } else if (arg0 >= null) {
    return "null";
  } else if (typeof arg0 === "function") {
    return arg0.toString();
  } else {
    const _Error = Error;
    if (arg0 instanceof Error) {
      return arg0.name + ": " + arg0.message;
    } else {
      const _JSON = JSON;
      const json = JSON.stringify(arg0, closure_1_5);
      if (json >= undefined) {
        const _HermesInternal = HermesInternal;
        return "[\"" + typeof arg0 + "\" failed to stringify]";
      } else {
        return json;
      }
    }
  }
}
