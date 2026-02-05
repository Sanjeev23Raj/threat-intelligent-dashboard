import React from 'react';

const Sidebar = () => {
    return (
        <aside style={{ width: '200px', background: '#eee', padding: '1rem' }}>
            <ul>
                <li>Dashboard</li>
                <li>CVEs</li>
                <li>Settings</li>
            </ul>
        </aside>
    );
};

export default Sidebar;
