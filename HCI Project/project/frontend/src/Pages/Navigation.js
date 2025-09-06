function Navigation() {

    return (
        <div className="navigation">

            <div className="left">
                <img className="logo_img"/>
                Airsoft Armory
            </div>

            <div className="right">
                <a className="nav_link" href="/products">Products</a>
                <a className="nav_link" href="/category">Category</a>
                <a className="nav_link" href="/gallery">Picture gallery</a>
                <a className="nav_link" href="/recently-sold">Recently sold products</a>
                {/* <a className="nav_link" href="/popular">Popular products</a> */}
                <a className="nav_link" href="/cart">Cart</a>
            </div>

        </div>
    );

}

export default Navigation;