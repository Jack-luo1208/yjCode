function buildUrlForBundle(arg0) {
  if (arg0.match(/^https?:\/\//)) {
    return arg0;
  } else {
    const _location = location;
    if (typeof location !== "undefined") {
      const _location2 = location;
      const text = `${str.replace(/\/+$/, "")}/`;
      return `${location.origin.replace(/\/+$/, "")}/` + arg0.replace(/^\/+/, "");
    } else {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Unable to determine the production URL where additional JavaScript chunks are hosted because the global \"location\" variable is not defined.");
      throw error;
    }
  }
}
