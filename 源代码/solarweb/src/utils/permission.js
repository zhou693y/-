export function hasPermission(perms) {
    let hasPermission = false;
    let permission = localStorage.getItem('userAuth');
    let index = permission.indexOf(perms);
    if (index > 0 || index == 0) {
        hasPermission = true;
    }
    return hasPermission;
}
