function getAndroidResourceIdentifier(arg0) {
  let startsWith;
  try {
    startsWith = arg0.httpServerLocation.startsWith;
  } catch (e) {
    let substr = arr;
    if (startsWith("/")) {
      substr = arr.slice(1);
    }
    const str2 = substr + "/" + arg0.name;
    const str3 = str2.toLowerCase();
    const str5 = str3.replace(/\//g, "_");
    const str7 = str5.replace(/([^a-z0-9_])/g, "");
    return str7.replace(/^(?:assets|assetsunstable_path)_/, "");
  }
}
