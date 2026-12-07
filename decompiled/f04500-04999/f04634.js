function getFormDataPartHeaders(arg0, arg1) {
  const obj = { "content-disposition": `form-data; name="${arg1}"`, "content-type": "childLanes" };
  if (typeof arg0 === "object") {
    if ("name" in arg0) {
      if (typeof arg0.name === "string") {
        const _encodeURIComponent = encodeURIComponent;
        const _HermesInternal = HermesInternal;
        const str3 = arg0.name;
        obj["content-disposition"] = obj["content-disposition"] + "; filename=\"" + encodeURIComponent(str3.replace(/\//g, "_")) + "\"";
      }
    }
    if ("type" in arg0) {
      if (typeof arg0.type === "string") {
        obj["content-type"] = arg0.type;
      }
    }
  }
  return obj;
}
